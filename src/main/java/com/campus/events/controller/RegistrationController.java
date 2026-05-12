package com.campus.events.controller;

import com.campus.events.dto.RegistrationDTO;
import com.campus.events.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.campus.events.service.OtpService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @Autowired
    private OtpService otpService;

    // ── Show Registration Form ────────────────────────────────────
    @GetMapping("/{eventId}")
    public String showForm(@PathVariable Long eventId, Model model) {
        RegistrationDTO dto = new RegistrationDTO();
        dto.setEventId(eventId);
        model.addAttribute("registrationDTO", dto);
        model.addAttribute("eventId", eventId);
        return "events/register-form";
    }

    // ── Process Registration ──────────────────────────────────────
    @PostMapping
    public String processRegistration(
            @Valid @ModelAttribute("registrationDTO") RegistrationDTO dto,
            BindingResult bindingResult,
            HttpSession session,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("eventId", dto.getEventId());
            return "events/register-form";
        }

        try {
            // Generate OTP and store registration in session temporarily
            otpService.generateAndSendOtp(dto.getStudentEmail());
            session.setAttribute("pendingRegistration", dto);
            
            return "redirect:/register/verify";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/register/" + dto.getEventId();
        }
    }

    // ── OTP Verification Flow ─────────────────────────────────────
    @GetMapping("/verify")
    public String showVerifyForm(HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        RegistrationDTO pending = (RegistrationDTO) session.getAttribute("pendingRegistration");
        if (pending == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "No pending registration found. Please register again.");
            return "redirect:/events";
        }
        model.addAttribute("email", pending.getStudentEmail());
        return "events/verify-otp";
    }

    @PostMapping("/verify")
    public String verifyOtp(@RequestParam String otp, HttpSession session, RedirectAttributes redirectAttributes) {
        RegistrationDTO pending = (RegistrationDTO) session.getAttribute("pendingRegistration");
        if (pending == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Session expired. Please register again.");
            return "redirect:/events";
        }

        boolean isValid = otpService.validateOtp(pending.getStudentEmail(), otp);
        if (!isValid) {
            redirectAttributes.addFlashAttribute("errorMessage", "Invalid OTP. Please try again.");
            return "redirect:/register/verify";
        }

        // OTP is valid! Finalize registration
        try {
            RegistrationDTO saved = registrationService.registerStudent(pending);
            session.removeAttribute("pendingRegistration"); // Clear session
            
            redirectAttributes.addFlashAttribute("successMessage",
                    "🎉 Successfully verified and registered! Check My Events to view your ticket.");
            redirectAttributes.addFlashAttribute("registeredEvent", saved.getEventTitle());
            return "redirect:/events/" + pending.getEventId();
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/register/" + pending.getEventId();
        }
    }

    @PostMapping("/resend-otp")
    public String resendOtp(HttpSession session, RedirectAttributes redirectAttributes) {
        RegistrationDTO pending = (RegistrationDTO) session.getAttribute("pendingRegistration");
        if (pending != null) {
            otpService.generateAndSendOtp(pending.getStudentEmail());
            redirectAttributes.addFlashAttribute("successMessage", "OTP has been resent to your email!");
        }
        return "redirect:/register/verify";
    }

    // ── Cancel Registration ───────────────────────────────────────
    @PostMapping("/cancel/{registrationId}")
    public String cancelRegistration(
            @PathVariable Long registrationId,
            @RequestParam(required = false) String email,
            RedirectAttributes redirectAttributes) {
        try {
            registrationService.cancelRegistration(registrationId);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Registration cancelled successfully.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/my-events?email=" + (email != null ? email : "");
    }

    // ── Ticket Verification ───────────────────────────────────────
    @GetMapping("/ticket/{id}")
    public String viewTicket(@PathVariable Long id, Model model) {
        try {
            RegistrationDTO dto = registrationService.getRegistrationById(id);
            model.addAttribute("ticket", dto);
            return "events/ticket";
        } catch (Exception e) {
            model.addAttribute("errorMessage", "Invalid Ticket: " + e.getMessage());
            return "error/error";
        }
    }
}
