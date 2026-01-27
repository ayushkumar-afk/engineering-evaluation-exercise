package com.nextjenlabs.exercise;

import com.nextjenlabs.exercise.dto.ErrorResponse;
import com.nextjenlabs.exercise.dto.QuestionRequest;
import com.nextjenlabs.exercise.dto.QuestionResponse;
import com.nextjenlabs.exercise.dto.ResponseRequest;
import com.nextjenlabs.exercise.dto.ResponseResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.fail;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class QuestionControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    private String base() {
        return "http://localhost:" + port;
    }

    // --- Happy path: POST /questions ---
    @Test
    void testPostQuestion_success() {
        QuestionRequest req = new QuestionRequest();
        req.setText("What is the capital?");
        req.setCity("Austin");

        ResponseEntity<QuestionResponse> res = restTemplate.postForEntity(
                base() + "/questions", req, QuestionResponse.class);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        QuestionResponse body = res.getBody();
        assertThat(body).isNotNull();
        assertThat(body.getId()).isPositive();
        assertThat(body.getText()).isEqualTo("What is the capital?");
        assertThat(body.getCity()).isEqualTo("Austin");
        assertThat(body.getCreatedAt()).isNotNull();
    }

    // --- Happy path: GET /questions?city= ---
    @Test
    void testGetQuestions_filteredByCity() {
        QuestionRequest req = new QuestionRequest();
        req.setText("Unique filter test");
        req.setCity("Portland");
        restTemplate.postForEntity(base() + "/questions", req, QuestionResponse.class);

        ResponseEntity<List> res = restTemplate.getForEntity(
                base() + "/questions?city=Portland", List.class);
        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody()).isNotEmpty();
        boolean found = res.getBody().stream()
                .anyMatch(o -> "Unique filter test".equals(((Map<?, ?>) o).get("text")));
        assertThat(found).isTrue();
    }

    // --- GET /questions?city= ---
    @Test
    void testGetQuestions_cityFilter() {
        QuestionRequest req = new QuestionRequest();
        req.setText("Dallas weather question");
        req.setCity("Dallas");
        restTemplate.postForEntity(base() + "/questions", req, QuestionResponse.class);

        ResponseEntity<List> res = restTemplate.getForEntity(
                base() + "/questions?city=dallas", List.class);

        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody()).as("Expected non-empty list when filtering by city")
                .isNotEmpty();
        boolean found = res.getBody().stream()
                .anyMatch(o -> "Dallas weather question".equals(((Map<?, ?>) o).get("text"))
                        && "Dallas".equals(((Map<?, ?>) o).get("city")));
        assertThat(found).as("Returned list should contain the question").isTrue();
    }

    // --- Happy path: POST /questions/{id}/responses ---
    @Test
    void testPostResponse_success() {
        QuestionRequest qReq = new QuestionRequest();
        qReq.setText("Q1");
        qReq.setCity("Boston");
        ResponseEntity<QuestionResponse> qRes = restTemplate.postForEntity(
                base() + "/questions", qReq, QuestionResponse.class);
        long qId = qRes.getBody().getId();

        ResponseRequest rReq = new ResponseRequest();
        rReq.setText("A valid response");
        ResponseEntity<ResponseResponse> rRes = restTemplate.postForEntity(
                base() + "/questions/" + qId + "/responses", rReq, ResponseResponse.class);

        assertThat(rRes.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        ResponseResponse body = rRes.getBody();
        assertThat(body).isNotNull();
        assertThat(body.getId()).isPositive();
        assertThat(body.getQuestionId()).isEqualTo(qId);
        assertThat(body.getText()).isEqualTo("A valid response");
        assertThat(body.getCreatedAt()).isNotNull();
    }

    // --- POST /questions/{id}/responses ---
    @Test
    void testCreateResponse_invalidBody() {
        QuestionRequest qReq = new QuestionRequest();
        qReq.setText("Need answers");
        qReq.setCity("Seattle");
        ResponseEntity<QuestionResponse> qRes = restTemplate.postForEntity(
                base() + "/questions", qReq, QuestionResponse.class);
        long qId = qRes.getBody().getId();

        ResponseRequest rReq = new ResponseRequest();
        rReq.setText("   ");

        try {
            restTemplate.postForEntity(
                    base() + "/questions/" + qId + "/responses", rReq, ResponseResponse.class);
            fail("Expected 400 for invalid request");
        } catch (HttpClientErrorException e) {
            assertThat(e.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
            String body = e.getResponseBodyAsString();
            assertThat(body).contains("VALIDATION_ERROR");
            assertThat(body).contains("text");
        }
    }

    // --- Happy path: GET /questions/{id}/responses ---
    @Test
    void testGetResponses_success() {
        QuestionRequest qReq = new QuestionRequest();
        qReq.setText("List responses test");
        qReq.setCity("Denver");
        ResponseEntity<QuestionResponse> qRes = restTemplate.postForEntity(
                base() + "/questions", qReq, QuestionResponse.class);
        long qId = qRes.getBody().getId();

        ResponseRequest rReq = new ResponseRequest();
        rReq.setText("First");
        restTemplate.postForEntity(base() + "/questions/" + qId + "/responses", rReq, ResponseResponse.class);
        rReq.setText("Second");
        restTemplate.postForEntity(base() + "/questions/" + qId + "/responses", rReq, ResponseResponse.class);

        ResponseEntity<List> res = restTemplate.getForEntity(
                base() + "/questions/" + qId + "/responses", List.class);
        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.OK);
        assertThat(res.getBody()).hasSize(2);
    }

    // --- 404: GET /questions/{id}/responses for missing question ---
    @Test
    void testGetResponses_questionNotFound() {
        try {
            ResponseEntity<ErrorResponse> res = restTemplate.getForEntity(
                    base() + "/questions/99999/responses", ErrorResponse.class);
            assertThat(res.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            assertThat(res.getBody()).isNotNull();
            assertThat(res.getBody().getError()).isEqualTo("NOT_FOUND");
            assertThat(res.getBody().getMessage()).contains("Question not found");
        } catch (HttpClientErrorException e) {
            assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            String body = e.getResponseBodyAsString();
            assertThat(body).contains("NOT_FOUND");
            assertThat(body).contains("Question not found");
        }
    }

    // --- 404: POST /questions/{id}/responses for missing question ---
    @Test
    void testPostResponse_questionNotFound() {
        ResponseRequest rReq = new ResponseRequest();
        rReq.setText("Some text");
        try {
            ResponseEntity<ErrorResponse> res = restTemplate.postForEntity(
                    base() + "/questions/99999/responses", rReq, ErrorResponse.class);
            assertThat(res.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            assertThat(res.getBody()).isNotNull();
            assertThat(res.getBody().getError()).isEqualTo("NOT_FOUND");
            assertThat(res.getBody().getMessage()).contains("Question not found");
        } catch (HttpClientErrorException e) {
            assertThat(e.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
            assertThat(e.getResponseBodyAsString()).contains("NOT_FOUND");
        }
    }

    // --- 400: POST /questions with empty text ---
    @Test
    void testPostQuestion_rejectsEmptyText() {
        QuestionRequest req = new QuestionRequest();
        req.setText("   ");
        req.setCity("Chicago");
        ResponseEntity<ErrorResponse> res = restTemplate.postForEntity(
                base() + "/questions", req, ErrorResponse.class);
        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getError()).isEqualTo("VALIDATION_ERROR");
        assertThat(res.getBody().getMessage()).contains("text");
    }

    // --- 400: POST /questions with empty city ---
    @Test
    void testPostQuestion_rejectsEmptyCity() {
        QuestionRequest req = new QuestionRequest();
        req.setText("Valid text");
        req.setCity("  ");
        ResponseEntity<ErrorResponse> res = restTemplate.postForEntity(
                base() + "/questions", req, ErrorResponse.class);
        assertThat(res.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(res.getBody()).isNotNull();
        assertThat(res.getBody().getError()).isEqualTo("VALIDATION_ERROR");
        assertThat(res.getBody().getMessage()).contains("city");
    }
}
