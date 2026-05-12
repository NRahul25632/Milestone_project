package com.campus.events.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegistrationDTO {

    private Long id;

    @NotNull(message = "Student name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String studentName;

    @NotNull(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    private String studentEmail;

    @NotNull(message = "Student ID is required")
    @Size(min = 3, max = 20, message = "Student ID must be 3–20 characters")
    private String studentId;

    @Size(max = 15, message = "Phone number must not exceed 15 characters")
    private String phone;

    @Size(max = 100, message = "Department must not exceed 100 characters")
    private String studentDepartment;

    private String yearOfStudy;

    private Long eventId;
    private String eventTitle;
    private String eventDate;
    private String eventLocation;
}
