package com.nextjenlabs.exercise.model;

import java.time.Instant;

public class Response {

    private final long id;
    private final long questionId;
    private final String text;
    private final Instant createdAt;

    public Response(long id, long questionId, String text, Instant createdAt) {
        this.id = id;
        this.questionId = questionId;
        this.text = text;
        this.createdAt = createdAt;
    }

    public long getId() {
        return id;
    }

    public long getQuestionId() {
        return questionId;
    }

    public String getText() {
        return text;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
