package com.nextjenlabs.exercise.service;

import com.nextjenlabs.exercise.dto.QuestionResponse;
import com.nextjenlabs.exercise.dto.ResponseResponse;
import com.nextjenlabs.exercise.exception.NotFoundException;
import com.nextjenlabs.exercise.exception.ValidationException;
import com.nextjenlabs.exercise.model.Question;
import com.nextjenlabs.exercise.model.Response;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class QuestionService {

    private final Map<Long, Question> questions = new ConcurrentHashMap<>();
    private final Map<Long, List<Response>> responsesByQuestionId = new ConcurrentHashMap<>();
    private final AtomicLong nextQuestionId = new AtomicLong(1);
    private final AtomicLong nextResponseId = new AtomicLong(1);

    public QuestionResponse createQuestion(String text, String city) {
        String t = text != null ? text.trim() : "";
        String c = city != null ? city.trim() : "";
        if (t.isEmpty()) {
            throw new ValidationException("text must be non-empty");
        }
        if (c.isEmpty()) {
            throw new ValidationException("city must be non-empty");
        }
        long id = nextQuestionId.getAndIncrement();
        Instant now = Instant.now();
        Question q = new Question(id, t, c, now);
        questions.put(id, q);
        return toResponse(q);
    }

    public List<QuestionResponse> getQuestionsByCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            return questions.values().stream()
                    .map(this::toResponse)
                    .collect(Collectors.toList());
        }
        return questions.values().stream()
                .filter(q -> q.getCity().equalsIgnoreCase(city))
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public QuestionResponse getQuestionById(long questionId) {
        Question q = questions.get(questionId);
        if (q == null) {
            throw new NotFoundException("Question not found");
        }
        return toResponse(q);
    }

    public ResponseResponse createResponse(long questionId, String text) {
        if (!questions.containsKey(questionId)) {
            throw new NotFoundException("Question not found");
        }
        String t = text != null ? text.trim() : "";
        if (t.isEmpty()) {
            throw new ValidationException("text must be non-empty");
        }
        long id = nextResponseId.getAndIncrement();
        Instant now = Instant.now();
        Response r = new Response(id, questionId, t, now);
        responsesByQuestionId.computeIfAbsent(questionId, k -> new ArrayList<>()).add(r);
        return toResponse(r);
    }

    public List<ResponseResponse> getResponses(long questionId) {
        if (!questions.containsKey(questionId)) {
            throw new NotFoundException("Question not found");
        }
        List<Response> list = responsesByQuestionId.getOrDefault(questionId, new ArrayList<>());
        return list.stream().map(this::toResponse).collect(Collectors.toList());
    }

    private QuestionResponse toResponse(Question q) {
        return new QuestionResponse(q.getId(), q.getText(), q.getCity(), q.getCreatedAt());
    }

    private ResponseResponse toResponse(Response r) {
        return new ResponseResponse(r.getId(), r.getQuestionId(), r.getText(), r.getCreatedAt());
    }
}
