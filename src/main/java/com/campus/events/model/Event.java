package com.campus.events.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "events")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Title is required")
    @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
    @Column(nullable = false, length = 150)
    private String title;

    @NotNull(message = "Description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    @Column(nullable = false)
    private LocalDate eventDate;

    @NotNull(message = "Start time is required")
    @Column(nullable = false)
    private String startTime;

    @NotNull(message = "End time is required")
    @Column(nullable = false)
    private String endTime;

    @NotNull(message = "Location is required")
    @Size(min = 3, max = 200, message = "Location must be between 3 and 200 characters")
    @Column(nullable = false, length = 200)
    private String location;

    @NotNull(message = "Department is required")
    @Column(nullable = false, length = 100)
    private String department;

    @NotNull(message = "Event type is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private EventType eventType;

    @Min(value = 1, message = "Maximum capacity must be at least 1")
    @Max(value = 10000, message = "Maximum capacity cannot exceed 10000")
    @Column(nullable = false)
    private Integer maxCapacity;

    @NotNull(message = "Organizer name is required")
    @Size(min = 2, max = 100, message = "Organizer name must be between 2 and 100 characters")
    @Column(nullable = false, length = 100)
    private String organizer;

    @Column(length = 500)
    private String imageUrl;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Registration> registrations = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public int getRegistrationCount() {
        return registrations != null ? registrations.size() : 0;
    }

    public boolean isFull() {
        return getRegistrationCount() >= maxCapacity;
    }

    public int getAvailableSeats() {
        return maxCapacity - getRegistrationCount();
    }
}
