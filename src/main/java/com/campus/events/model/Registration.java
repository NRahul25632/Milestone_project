package com.campus.events.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations",
       uniqueConstraints = @UniqueConstraint(columnNames = {"student_email", "event_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Registration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Student name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    @Column(name = "student_name", nullable = false, length = 100)
    private String studentName;

    @NotNull(message = "Email is required")
    @Email(message = "Please provide a valid email address")
    @Column(name = "student_email", nullable = false, length = 150)
    private String studentEmail;

    @NotNull(message = "Student ID is required")
    @Size(min = 3, max = 20, message = "Student ID must be between 3 and 20 characters")
    @Column(name = "student_id", nullable = false, length = 20)
    private String studentId;

    @Size(max = 15, message = "Phone number must not exceed 15 characters")
    @Column(name = "phone", length = 15)
    private String phone;

    @Size(max = 100, message = "Department must not exceed 100 characters")
    @Column(name = "department", length = 100)
    private String studentDepartment;

    @Column(name = "year_of_study", length = 10)
    private String yearOfStudy;

    @Column(name = "registration_date", nullable = false, updatable = false)
    private LocalDateTime registrationDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @PrePersist
    protected void onCreate() {
        registrationDate = LocalDateTime.now();
    }
}
