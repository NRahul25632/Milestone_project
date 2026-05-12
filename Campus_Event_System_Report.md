# Campus Event Management System - Project Report

## 1. Project Overview
**Project Name:** Smart Campus Event Management System  
**Description:** A full-stack campus event management system that enables administrators to manage events and allows students to register for them seamlessly.  
**Architecture Pattern:** MVC (Model-View-Controller)

## 2. Technology Stack & Frameworks
* **Backend Framework:** Spring Boot 3.2.4
* **Language:** Java 17
* **Web Layer:** Spring Web MVC
* **Security:** Spring Security
* **Data Access:** Spring Data JPA / Hibernate
* **Database:** H2 (In-Memory Database)
* **Template Engine:** Thymeleaf
* **Utilities:** Lombok (for boilerplate code reduction)

## 3. Project Architecture

The application follows a layered architecture typical of Spring Boot applications:

```mermaid
graph TD
    Client[Web Browser] -->|HTTP Requests| Controllers[Controller Layer]
    Controllers -->|DTOs / Domain Models| Services[Service Layer / Business Logic]
    Services -->|Entities| Repositories[Repository Layer / Data Access]
    Repositories -->|JPA/Hibernate| DB[(H2 Database)]
    
    Controllers -->|Model Data| Views[Thymeleaf Views]
    Views -->|HTML/CSS| Client
```

## 4. Key Components

### 4.1 Models (Entities)
* **`Event`**: Represents an event on campus (e.g., name, date, location, description).
* **`EventType`**: Enum or entity categorizing the event (e.g., Workshop, Seminar, Cultural).
* **`Registration`**: Represents a student's registration for a specific event, mapping a participant to an event.

### 4.2 Controllers
* **`HomeController`**: Manages the public-facing pages, displaying available events.
* **`AdminController`**: Secured endpoints for administrators to create, update, and delete events.
* **`RegistrationController`**: Handles user submissions for event registrations.
* **`EventApiController`**: Provides RESTful endpoints, likely for frontend asynchronous operations or mobile integrations.

### 4.3 Repositories
* **`EventRepository`**: Interface extending `JpaRepository` for CRUD operations on `Event`.
* **`RegistrationRepository`**: Interface extending `JpaRepository` for CRUD operations on `Registration`.

## 5. Data Flow Diagram

The following diagram illustrates how data flows when a student registers for an event:

```mermaid
sequenceDiagram
    participant User as Student (Browser)
    participant HC as HomeController
    participant View as Thymeleaf View
    participant RC as RegistrationController
    participant Repo as RegistrationRepository
    participant DB as H2 Database

    User->>HC: GET /events
    HC->>Repo: Fetch all events
    Repo-->>HC: List of Events
    HC->>View: Render events list
    View-->>User: HTML Page with Events
    
    User->>RC: POST /register (Event ID, Student Info)
    RC->>RC: Validate Input Data
    RC->>Repo: save(Registration)
    Repo->>DB: INSERT INTO registration
    DB-->>Repo: Success
    Repo-->>RC: Registration Object
    RC->>View: Redirect to Success Page
    View-->>User: Registration Confirmation
```

## 6. Directory Structure
* `src/main/java/com/campus/events/`
  * `config/` - Configuration classes (e.g., SecurityConfig)
  * `controller/` - MVC Controllers and REST APIs
  * `model/` - JPA Entities
  * `repository/` - Spring Data JPA Repositories
  * `service/` - Business logic layer (if applicable)
  * `dto/` - Data Transfer Objects
  * `exception/` - Custom Exception handlers
* `src/main/resources/`
  * `application.properties` - Application & DB Configurations
  * `templates/` - Thymeleaf HTML templates
  * `static/` - CSS, JS, and Images

## 7. Security Implementations
The application integrates **Spring Security** to secure the administration panel. Endpoints mapped to `/admin/**` require authentication, whereas public endpoints like viewing events and registering are open to students. Thymeleaf extras are used to conditionally render UI elements based on authentication status.

---
*Report auto-generated for Smart Campus Event Management System.*
