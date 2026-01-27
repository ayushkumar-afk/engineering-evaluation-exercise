package com.nextjenlabs.exercise.dto;

public class QuestionRequest {

    private String text;
    private String city;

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
}
