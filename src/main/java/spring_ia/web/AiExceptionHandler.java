package spring_ia.web;

import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AiExceptionHandler {

  @ExceptionHandler(NonTransientAiException.class)
  public ResponseEntity<Map<String, Object>> handleAiQuota(NonTransientAiException exception) {

    Map<String, Object> body = new HashMap<>();
    body.put("error", "AI temporarily unavailable");
    body.put("detail", "The usage limit has been reached. Please try again later.");

    return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(body);
  }
}
