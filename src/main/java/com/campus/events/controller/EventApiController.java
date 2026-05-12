package com.campus.events.controller;

import com.campus.events.dto.EventDTO;
import com.campus.events.dto.RegistrationDTO;
import com.campus.events.model.EventType;
import com.campus.events.service.EventService;
import com.campus.events.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EventApiController {

    @Autowired
    private EventService eventService;

    @Autowired
    private RegistrationService registrationService;

    // ── Events REST API ───────────────────────────────────────────

    @GetMapping("/events")
    public ResponseEntity<List<EventDTO>> getAllEvents(
            @RequestParam(required = false) String upcoming) {
        if ("true".equalsIgnoreCase(upcoming)) {
            return ResponseEntity.ok(eventService.getAllUpcomingEvents());
        }
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @GetMapping("/events/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @GetMapping("/events/search")
    public ResponseEntity<List<EventDTO>> searchEvents(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String eventType,
            @RequestParam(required = false) String startDate,
            @RequestParam(required = false) String endDate) {

        EventType type = (eventType != null && !eventType.isBlank())
                ? EventType.valueOf(eventType) : null;
        LocalDate start = (startDate != null && !startDate.isBlank())
                ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isBlank())
                ? LocalDate.parse(endDate) : null;

        return ResponseEntity.ok(
                eventService.searchEvents(title, department, type, start, end));
    }

    @PostMapping("/events")
    public ResponseEntity<EventDTO> createEvent(@Valid @RequestBody EventDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.createEvent(dto));
    }

    @PutMapping("/events/{id}")
    public ResponseEntity<EventDTO> updateEvent(
            @PathVariable Long id, @Valid @RequestBody EventDTO dto) {
        return ResponseEntity.ok(eventService.updateEvent(id, dto));
    }

    @DeleteMapping("/events/{id}")
    public ResponseEntity<Map<String, String>> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok(Map.of("message", "Event deleted successfully"));
    }

    // ── Registrations REST API ────────────────────────────────────

    @PostMapping("/registrations")
    public ResponseEntity<RegistrationDTO> register(@Valid @RequestBody RegistrationDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(registrationService.registerStudent(dto));
    }

    @GetMapping("/registrations/event/{eventId}")
    public ResponseEntity<List<RegistrationDTO>> registrationsByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(registrationService.getRegistrationsForEvent(eventId));
    }

    @GetMapping("/registrations/student")
    public ResponseEntity<List<RegistrationDTO>> registrationsByStudent(
            @RequestParam(required = false) String email,
            @RequestParam(required = false) String studentId) {
        if (email != null) {
            return ResponseEntity.ok(registrationService.getRegistrationsByEmail(email));
        }
        return ResponseEntity.ok(registrationService.getRegistrationsByStudentId(studentId));
    }

    // ── Statistics REST API ───────────────────────────────────────

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = Map.of(
            "totalEvents",          eventService.countTotalEvents(),
            "upcomingEvents",       eventService.countUpcomingEvents(),
            "totalRegistrations",   registrationService.getTotalRegistrations(),
            "eventTypeStats",       eventService.getEventTypeStats(),
            "registrationsPerEvent",registrationService.getRegistrationsPerEvent(),
            "registrationsPerDept", registrationService.getRegistrationsPerDepartment()
        );
        return ResponseEntity.ok(stats);
    }

    @GetMapping("/departments")
    public ResponseEntity<List<String>> getDepartments() {
        return ResponseEntity.ok(eventService.getAllDepartments());
    }
}
