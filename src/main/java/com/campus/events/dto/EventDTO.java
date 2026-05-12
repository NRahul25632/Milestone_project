package com.campus.events.dto;

import com.campus.events.model.EventType;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventDTO {

    private Long id;

    @NotNull(message = "Title is required")
    @Size(min = 3, max = 150, message = "Title must be between 3 and 150 characters")
    private String title;

    @NotNull(message = "Description is required")
    @Size(min = 10, max = 2000, message = "Description must be between 10 and 2000 characters")
    private String description;

    @NotNull(message = "Event date is required")
    @Future(message = "Event date must be in the future")
    private LocalDate eventDate;

    @NotNull(message = "Start time is required")
    private String startTime;

    @NotNull(message = "End time is required")
    private String endTime;

    @NotNull(message = "Location is required")
    @Size(min = 3, max = 200)
    private String location;

    @NotNull(message = "Department is required")
    private String department;

    @NotNull(message = "Event type is required")
    private EventType eventType;

    @NotNull(message = "Max capacity is required")
    @Min(value = 1, message = "Must have at least 1 seat")
    @Max(value = 10000, message = "Cannot exceed 10000 seats")
    private Integer maxCapacity;

    @NotNull(message = "Organizer is required")
    @Size(min = 2, max = 100)
    private String organizer;

    private String imageUrl;
    private int registrationCount;
    private int availableSeats;
    private boolean full;
}
