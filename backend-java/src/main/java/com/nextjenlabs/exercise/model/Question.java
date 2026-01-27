package com.nextjenlabs.exercise.model;

import java.time.Instant;

public class Question {

    private final long id;
    private final String text;
    private final String city;
    private final Instant createdAt;

    public Question(long id, String text, String city, Instant createdAt) {
        this.id = id;
        this.text = text;
        this.city = city;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public String getCity() {
        return city;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
