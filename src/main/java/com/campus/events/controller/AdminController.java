package com.campus.events.controller;

import com.campus.events.dto.EventDTO;
import com.campus.events.model.EventType;
import com.campus.events.service.EventService;
import com.campus.events.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService registrationService;

    // ── Login Page ────────────────────────────────────────────────
    @GetMapping("/login")
    public String loginPage(@RequestParam(required = false) String error, Model model) {
        if (error != null) model.addAttribute("loginError", true);
        return "admin/login";
    }

    // ── Admin Dashboard ───────────────────────────────────────────
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("totalEvents",       eventService.countTotalEvents());
        model.addAttribute("upcomingEvents",    eventService.countUpcomingEvents());
        model.addAttribute("totalRegistrations",registrationService.getTotalRegistrations());
        model.addAttribute("eventTypeStats",    eventService.getEventTypeStats());
        model.addAttribute("registrationsPerEvent", registrationService.getRegistrationsPerEvent());
        model.addAttribute("registrationsPerDept",  registrationService.getRegistrationsPerDepartment());
        model.addAttribute("recentEvents", eventService.getAllEvents().stream().limit(5).toList());
        return "admin/dashboard";
    }

    // ── List All Events ───────────────────────────────────────────
    @GetMapping("/events")
    public String listEvents(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String eventType,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            Model model) {

        if (title != null || department != null || eventType != null
                || startDate != null || endDate != null) {
            EventType type = (eventType != null && !eventType.isBlank())
                    ? EventType.valueOf(eventType) : null;
            LocalDate start = (startDate != null && !startDate.isBlank())
                    ? LocalDate.parse(startDate) : null;
            LocalDate end = (endDate != null && !endDate.isBlank())
                    ? LocalDate.parse(endDate) : null;
            model.addAttribute("events", eventService.searchEvents(title, department, type, start, end));
            model.addAttribute("searchTitle", title);
            model.addAttribute("searchDept", department);
            model.addAttribute("searchType", eventType);
            model.addAttribute("searchStart", startDate);
            model.addAttribute("searchEnd", endDate);
        } else {
            model.addAttribute("events", eventService.getAllEvents());
        }

        model.addAttribute("departments", eventService.getAllDepartments());
        model.addAttribute("eventTypes", EventType.values());
        model.addAttribute("isPastEvents", false);
        return "admin/events/list";
    }

    // ── List Past Events ──────────────────────────────────────────
    @GetMapping("/events/past")
    public String listPastEvents(Model model) {
        model.addAttribute("events", eventService.getAllPastEvents());
        model.addAttribute("departments", eventService.getAllDepartments());
        model.addAttribute("eventTypes", EventType.values());
        model.addAttribute("isPastEvents", true);
        return "admin/events/list";
    }

    // ── Create Event Form ─────────────────────────────────────────
    @GetMapping("/events/new")
    public String createEventForm(Model model) {
        model.addAttribute("eventDTO", new EventDTO());
        model.addAttribute("eventTypes", EventType.values());
        model.addAttribute("formTitle", "Create New Event");
        model.addAttribute("formAction", "/admin/events");
        return "admin/events/form";
    }

    // ── Save New Event ────────────────────────────────────────────
    @PostMapping("/events")
    public String saveEvent(
            @Valid @ModelAttribute("eventDTO") EventDTO dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("eventTypes", EventType.values());
            model.addAttribute("formTitle", "Create New Event");
            model.addAttribute("formAction", "/admin/events");
            return "admin/events/form";
        }
        eventService.createEvent(dto);
        redirectAttributes.addFlashAttribute("successMessage", "Event created successfully!");
        return "redirect:/admin/events";
    }

    // ── Edit Event Form ───────────────────────────────────────────
    @GetMapping("/events/{id}/edit")
    public String editEventForm(@PathVariable Long id, Model model) {
        model.addAttribute("eventDTO", eventService.getEventById(id));
        model.addAttribute("eventTypes", EventType.values());
        model.addAttribute("formTitle", "Edit Event");
        model.addAttribute("formAction", "/admin/events/" + id);
        return "admin/events/form";
    }

    // ── Update Event ──────────────────────────────────────────────
    @PostMapping("/events/{id}")
    public String updateEvent(
            @PathVariable Long id,
            @Valid @ModelAttribute("eventDTO") EventDTO dto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {

        if (bindingResult.hasErrors()) {
            model.addAttribute("eventTypes", EventType.values());
            model.addAttribute("formTitle", "Edit Event");
            model.addAttribute("formAction", "/admin/events/" + id);
            return "admin/events/form";
        }
        eventService.updateEvent(id, dto);
        redirectAttributes.addFlashAttribute("successMessage", "Event updated successfully!");
        return "redirect:/admin/events";
    }

    // ── Delete Event ──────────────────────────────────────────────
    @PostMapping("/events/{id}/delete")
    public String deleteEvent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        eventService.deleteEvent(id);
        redirectAttributes.addFlashAttribute("successMessage", "Event deleted successfully!");
        return "redirect:/admin/events";
    }

    // ── Event Registrations ───────────────────────────────────────
    @GetMapping("/events/{id}/registrations")
    public String eventRegistrations(@PathVariable Long id, Model model) {
        model.addAttribute("event", eventService.getEventById(id));
        model.addAttribute("registrations", registrationService.getRegistrationsForEvent(id));
        return "admin/registrations";
    }

    // ── All Registrations Stats ───────────────────────────────────
    @GetMapping("/registrations")
    public String allRegistrations(Model model) {
        model.addAttribute("registrations", registrationService.getAllRegistrations());
        model.addAttribute("registrationsPerEvent", registrationService.getRegistrationsPerEvent());
        model.addAttribute("registrationsPerDept",  registrationService.getRegistrationsPerDepartment());
        model.addAttribute("totalRegistrations",    registrationService.getTotalRegistrations());
        return "admin/registrations";
    }
}
