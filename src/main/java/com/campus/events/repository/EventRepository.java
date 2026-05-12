package com.campus.events.repository;

import com.campus.events.model.Event;
import com.campus.events.model.EventType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {

    // Find upcoming events (date >= today), ordered by eventDate
    List<Event> findByEventDateGreaterThanEqualOrderByEventDateAsc(LocalDate date);

    // Find past events (date < today), ordered by eventDate descending
    List<Event> findByEventDateLessThanOrderByEventDateDesc(LocalDate date);

    // Filter by department
    List<Event> findByDepartmentIgnoreCaseContainingOrderByEventDateAsc(String department);

    // Filter by event type
    List<Event> findByEventTypeOrderByEventDateAsc(EventType eventType);

    // Filter by date range
    List<Event> findByEventDateBetweenOrderByEventDateAsc(LocalDate startDate, LocalDate endDate);

    // Search queries
    @Query("SELECT e FROM Event e WHERE " +
           "(:title IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
           "(:department IS NULL OR LOWER(e.department) LIKE LOWER(CONCAT('%', :department, '%'))) AND " +
           "(:eventType IS NULL OR e.eventType = :eventType) AND " +
           "(:startDate IS NULL OR e.eventDate >= :startDate) AND " +
           "(:endDate IS NULL OR e.eventDate <= :endDate) " +
           "ORDER BY e.eventDate ASC")
    List<Event> searchEvents(
            @Param("title") String title,
            @Param("department") String department,
            @Param("eventType") EventType eventType,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate
    );

    // Get all distinct departments
    @Query("SELECT DISTINCT e.department FROM Event e ORDER BY e.department")
    List<String> findDistinctDepartments();

    // Count events by type (for stats)
    @Query("SELECT e.eventType, COUNT(e) FROM Event e GROUP BY e.eventType")
    List<Object[]> countByEventType();

    // Upcoming events count
    @Query("SELECT COUNT(e) FROM Event e WHERE e.eventDate >= :today")
    long countUpcomingEvents(@Param("today") LocalDate today);
}
