package com.campus.events.controller;

import com.campus.events.dto.EventDTO;
import com.campus.events.model.EventType;
import com.campus.events.service.EventService;
import com.campus.events.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService registrationService;

    // ── Student Home Page ─────────────────────────────────────────
    @GetMapping("/")
    public String home(Model model) {
        List<EventDTO> upcoming = eventService.getAllUpcomingEvents();
        // Show only first 6 on home page
        model.addAttribute("featuredEvents", upcoming.stream().limit(6).toList());
        model.addAttribute("totalEvents", eventService.countUpcomingEvents());
        model.addAttribute("totalRegistrations", registrationService.getTotalRegistrations());
        model.addAttribute("eventTypes", EventType.values());
        return "index";
    }

    // ── Browse All Events ─────────────────────────────────────────
    @GetMapping("/events")
    public String browseEvents(Model model) {
        model.addAttribute("events", eventService.getAllUpcomingEvents());
        model.addAttribute("departments", eventService.getAllDepartments());
        model.addAttribute("eventTypes", EventType.values());
        return "events/list";
    }

    // ── Event Detail Page ─────────────────────────────────────────
    @GetMapping("/events/{id}")
    public String eventDetail(@PathVariable Long id, Model model) {
        EventDTO event = eventService.getEventById(id);
        model.addAttribute("event", event);
        model.addAttribute("registrationCount", event.getRegistrationCount());
        return "events/detail";
    }

    // ── Search Events ─────────────────────────────────────────────
    @GetMapping("/events/search")
    public String searchEvents(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String eventType,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate,
            Model model) {

        EventType type = (eventType != null && !eventType.isBlank())
                ? EventType.valueOf(eventType) : null;
        LocalDate start = (startDate != null && !startDate.isBlank())
                ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isBlank())
                ? LocalDate.parse(endDate) : null;

        List<EventDTO> results = eventService.searchEvents(
                title, department, type, start, end);

        model.addAttribute("events", results);
        model.addAttribute("departments", eventService.getAllDepartments());
        model.addAttribute("eventTypes", EventType.values());
        model.addAttribute("searchTitle", title);
        model.addAttribute("searchDept", department);
        model.addAttribute("searchType", eventType);
        model.addAttribute("searchStart", startDate);
        model.addAttribute("searchEnd", endDate);
        return "events/list";
    }

    // ── My Registered Events ──────────────────────────────────────
    @GetMapping("/my-events")
    public String myEvents(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String studentId,
            Model model) {

        if (email != null && !email.isBlank()) {
            model.addAttribute("registrations",
                    registrationService.getRegistrationsByEmail(email));
            model.addAttribute("searchEmail", email);
        } else if (studentId != null && !studentId.isBlank()) {
            model.addAttribute("registrations",
                    registrationService.getRegistrationsByStudentId(studentId));
            model.addAttribute("searchStudentId", studentId);
        }
        return "events/my-events";
    }
}
