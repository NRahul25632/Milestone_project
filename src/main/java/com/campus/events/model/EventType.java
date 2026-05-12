package com.campus.events.model;

public enum EventType {
    WORKSHOP("Workshop"),
    SEMINAR("Seminar"),
    CONFERENCE("Conference"),
    CULTURAL("Cultural"),
    SPORTS("Sports"),
    HACKATHON("Hackathon"),
    WEBINAR("Webinar"),
    LECTURE("Lecture");

    private final String displayName;

    EventType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
