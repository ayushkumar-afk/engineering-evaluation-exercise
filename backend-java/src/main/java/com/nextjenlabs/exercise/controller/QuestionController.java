package com.nextjenlabs.exercise.controller;

import com.nextjenlabs.exercise.dto.QuestionRequest;
import com.nextjenlabs.exercise.dto.QuestionResponse;
import com.nextjenlabs.exercise.dto.ResponseRequest;
import com.nextjenlabs.exercise.dto.ResponseResponse;
import com.nextjenlabs.exercise.exception.ValidationException;
import com.nextjenlabs.exercise.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public ResponseEntity<QuestionResponse> createQuestion(@RequestBody QuestionRequest request) {
        String text = request.getText();
        String city = request.getCity();
        if (text == null || text.trim().isEmpty()) {
            throw new ValidationException("text must be non-empty");
        }
        if (city == null || city.trim().isEmpty()) {
            throw new ValidationException("city must be non-empty");
        }
        QuestionResponse created = questionService.createQuestion(text, city);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getQuestions(@RequestParam(required = false) String city) {
        List<QuestionResponse> list = questionService.getQuestionsByCity(city);
        return ResponseEntity.ok(list);
    }

    @PostMapping("/{questionId}/responses")
    public ResponseEntity<ResponseResponse> createResponse(
            @PathVariable long questionId,
            @RequestBody ResponseRequest request) {
        ResponseResponse created = questionService.createResponse(questionId, request.getText());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{questionId}/responses")
    public ResponseEntity<List<ResponseResponse>> getResponses(@PathVariable long questionId) {
        List<ResponseResponse> list = questionService.getResponses(questionId);
        return ResponseEntity.ok(list);
    }
}
