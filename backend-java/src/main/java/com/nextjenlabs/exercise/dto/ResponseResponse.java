package com.nextjenlabs.exercise.dto;

import java.time.Instant;

public class ResponseResponse {

    private long id;
    private long questionId;
    private String text;
    private Instant createdAt;

    public ResponseResponse() {
    }

    public ResponseResponse(long id, long questionId, String text, Instant createdAt) {
        this.id = id;
        this.questionId = questionId;
        this.text = text;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(long questionId) {
        this.questionId = questionId;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
