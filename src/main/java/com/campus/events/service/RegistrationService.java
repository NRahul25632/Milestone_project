package com.campus.events.service;

import com.campus.events.dto.RegistrationDTO;
import com.campus.events.exception.RegistrationException;
import com.campus.events.model.Event;
import com.campus.events.model.Registration;
import com.campus.events.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventService eventService;

    // ─── Register student ─────────────────────────────────────────

    public RegistrationDTO registerStudent(RegistrationDTO dto) {
        // Validate event exists
        Event event = eventService.getEventEntityById(dto.getEventId());

        // Check duplicate
        if (registrationRepository.existsByStudentEmailAndEventId(dto.getStudentEmail(), dto.getEventId())) {
            throw new RegistrationException(
                "You are already registered for '" + event.getTitle() + "' with this email.");
        }

        // Check capacity
        if (event.isFull()) {
            throw new RegistrationException(
                "Sorry, '" + event.getTitle() + "' is fully booked. No seats available.");
        }

        Registration reg = Registration.builder()
                .studentName(dto.getStudentName())
                .studentEmail(dto.getStudentEmail())
                .studentId(dto.getStudentId())
                .phone(dto.getPhone())
                .studentDepartment(dto.getStudentDepartment())
                .yearOfStudy(dto.getYearOfStudy())
                .event(event)
                .build();

        Registration saved = registrationRepository.save(reg);
        return toDTO(saved);
    }

    // ─── Student's registrations ──────────────────────────────────

    @Transactional(readOnly = true)
    public RegistrationDTO getRegistrationById(Long id) {
        Registration reg = registrationRepository.findById(id)
                .orElseThrow(() -> new RegistrationException("Registration not found with ID: " + id));
        return toDTO(reg);
    }

    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsByEmail(String email) {
        return registrationRepository.findByStudentEmailOrderByRegistrationDateDesc(email)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsByStudentId(String studentId) {
        return registrationRepository.findByStudentIdOrderByRegistrationDateDesc(studentId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    // ─── Admin – all registrations for an event ───────────────────

    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsForEvent(Long eventId) {
        return registrationRepository.findByEventIdOrderByRegistrationDateDesc(eventId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<RegistrationDTO> getAllRegistrations() {
        return registrationRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    // ─── Statistics ────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Map<String, Long> getRegistrationsPerEvent() {
        Map<String, Long> stats = new HashMap<>();
        registrationRepository.countRegistrationsPerEvent()
                .forEach(row -> stats.put((String) row[0], ((Number) row[1]).longValue()));
        return stats;
    }

    @Transactional(readOnly = true)
    public Map<String, Long> getRegistrationsPerDepartment() {
        Map<String, Long> stats = new HashMap<>();
        registrationRepository.countRegistrationsPerDepartment()
                .forEach(row -> stats.put(
                        row[0] != null ? row[0].toString() : "Unknown",
                        ((Number) row[1]).longValue()));
        return stats;
    }

    @Transactional(readOnly = true)
    public long getTotalRegistrations() {
        return registrationRepository.totalRegistrations();
    }

    // ─── Delete ────────────────────────────────────────────────────

    public void cancelRegistration(Long registrationId) {
        if (!registrationRepository.existsById(registrationId)) {
            throw new RegistrationException("Registration not found with ID: " + registrationId);
        }
        registrationRepository.deleteById(registrationId);
    }

    // ─── Mapper ────────────────────────────────────────────────────

    private RegistrationDTO toDTO(Registration r) {
        return RegistrationDTO.builder()
                .id(r.getId())
                .studentName(r.getStudentName())
                .studentEmail(r.getStudentEmail())
                .studentId(r.getStudentId())
                .phone(r.getPhone())
                .studentDepartment(r.getStudentDepartment())
                .yearOfStudy(r.getYearOfStudy())
                .eventId(r.getEvent().getId())
                .eventTitle(r.getEvent().getTitle())
                .eventDate(r.getEvent().getEventDate().toString())
                .eventLocation(r.getEvent().getLocation())
                .build();
    }
}
