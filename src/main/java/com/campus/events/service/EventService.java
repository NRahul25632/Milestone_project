package com.campus.events.service;

import com.campus.events.dto.EventDTO;
import com.campus.events.exception.EventNotFoundException;
import com.campus.events.model.Event;
import com.campus.events.model.EventType;
import com.campus.events.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    // ─── Read operations ───────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<EventDTO> getAllUpcomingEvents() {
        return eventRepository
                .findByEventDateGreaterThanEqualOrderByEventDateAsc(LocalDate.now())
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EventDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<EventDTO> getAllPastEvents() {
        return eventRepository.findByEventDateLessThanOrderByEventDateDesc(LocalDate.now())
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public EventDTO getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
        return toDTO(event);
    }

    @Transactional(readOnly = true)
    public Event getEventEntityById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    // ─── Search & filter ───────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<EventDTO> searchEvents(String title, String department,
                                       EventType eventType,
                                       LocalDate startDate, LocalDate endDate) {
        return eventRepository.searchEvents(title, department, eventType, startDate, endDate)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<String> getAllDepartments() {
        return eventRepository.findDistinctDepartments();
    }

    // ─── Write operations ──────────────────────────────────────────

    public EventDTO createEvent(EventDTO dto) {
        Event event = toEntity(dto);
        return toDTO(eventRepository.save(event));
    }

    public EventDTO updateEvent(Long id, EventDTO dto) {
        Event existing = eventRepository.findById(id)
                .orElseThrow(() -> new EventNotFoundException(id));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setEventDate(dto.getEventDate());
        existing.setStartTime(dto.getStartTime());
        existing.setEndTime(dto.getEndTime());
        existing.setLocation(dto.getLocation());
        existing.setDepartment(dto.getDepartment());
        existing.setEventType(dto.getEventType());
        existing.setMaxCapacity(dto.getMaxCapacity());
        existing.setOrganizer(dto.getOrganizer());
        existing.setImageUrl(dto.getImageUrl());
        return toDTO(eventRepository.save(existing));
    }

    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new EventNotFoundException(id);
        }
        eventRepository.deleteById(id);
    }

    // ─── Statistics ────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public Map<String, Long> getEventTypeStats() {
        Map<String, Long> stats = new HashMap<>();
        eventRepository.countByEventType()
                .forEach(row -> {
                    String displayName;
                    if (row[0] instanceof EventType) {
                        displayName = ((EventType) row[0]).getDisplayName();
                    } else if (row[0] != null) {
                        try {
                            displayName = EventType.valueOf(row[0].toString()).getDisplayName();
                        } catch (Exception e) {
                            displayName = row[0].toString();
                        }
                    } else {
                        displayName = "Unknown";
                    }
                    stats.put(displayName, ((Number) row[1]).longValue());
                });
        return stats;
    }

    @Transactional(readOnly = true)
    public long countUpcomingEvents() {
        return eventRepository.countUpcomingEvents(LocalDate.now());
    }

    @Transactional(readOnly = true)
    public long countTotalEvents() {
        return eventRepository.count();
    }

    // ─── Mapper helpers ────────────────────────────────────────────

    public EventDTO toDTO(Event event) {
        return EventDTO.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .eventDate(event.getEventDate())
                .startTime(event.getStartTime())
                .endTime(event.getEndTime())
                .location(event.getLocation())
                .department(event.getDepartment())
                .eventType(event.getEventType())
                .maxCapacity(event.getMaxCapacity())
                .organizer(event.getOrganizer())
                .imageUrl(event.getImageUrl())
                .registrationCount(event.getRegistrationCount())
                .availableSeats(event.getAvailableSeats())
                .full(event.isFull())
                .build();
    }

    private Event toEntity(EventDTO dto) {
        return Event.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .eventDate(dto.getEventDate())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .location(dto.getLocation())
                .department(dto.getDepartment())
                .eventType(dto.getEventType())
                .maxCapacity(dto.getMaxCapacity())
                .organizer(dto.getOrganizer())
                .imageUrl(dto.getImageUrl())
                .build();
    }
}
