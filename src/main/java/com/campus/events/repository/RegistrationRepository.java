package com.campus.events.repository;

import com.campus.events.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    // Find all registrations for a specific event
    List<Registration> findByEventIdOrderByRegistrationDateDesc(Long eventId);

    // Find registrations by student email
    List<Registration> findByStudentEmailOrderByRegistrationDateDesc(String studentEmail);

    // Find registrations by student ID
    List<Registration> findByStudentIdOrderByRegistrationDateDesc(String studentId);

    // Check if student already registered for an event
    boolean existsByStudentEmailAndEventId(String studentEmail, Long eventId);

    // Find specific registration
    Optional<Registration> findByStudentEmailAndEventId(String studentEmail, Long eventId);

    // Count registrations per event (for statistics)
    @Query("SELECT e.title, COUNT(r) FROM Registration r JOIN r.event e GROUP BY e.id, e.title ORDER BY COUNT(r) DESC")
    List<Object[]> countRegistrationsPerEvent();

    // Count registrations per department
    @Query("SELECT r.studentDepartment, COUNT(r) FROM Registration r GROUP BY r.studentDepartment ORDER BY COUNT(r) DESC")
    List<Object[]> countRegistrationsPerDepartment();

    // Total registration count
    @Query("SELECT COUNT(r) FROM Registration r")
    long totalRegistrations();

    // Registrations for events of a specific type
    @Query("SELECT r FROM Registration r JOIN r.event e WHERE e.eventType = :eventType")
    List<Registration> findByEventType(@Param("eventType") com.campus.events.model.EventType eventType);
}
