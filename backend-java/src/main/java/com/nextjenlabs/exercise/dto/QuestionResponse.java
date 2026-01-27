package com.nextjenlabs.exercise.dto;

import java.time.Instant;

public class QuestionResponse {

    private long id;
    private String text;
    private String city;
    private Instant createdAt;

    public QuestionResponse() {
    }

    public QuestionResponse(long id, String text, String city, Instant createdAt) {
        this.id = id;
        this.text = text;
        this.city = city;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
