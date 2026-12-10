package dev.astrix.spring.orders.api;

import dev.astrix.spring.orders.service.OrderNotFoundException;
import java.net.URI;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Maps application exceptions to stable HTTP Problem Details responses.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

    /**
     * Converts a missing order into an HTTP 404 response.
     *
     * @param exception missing-order exception
     * @return problem details for the caller
     */
    @ExceptionHandler(OrderNotFoundException.class)
    public ProblemDetail handleNotFound(OrderNotFoundException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, exception.getMessage());
        problem.setTitle("Order not found");
        problem.setType(URI.create("https://example.invalid/problems/order-not-found"));
        return problem;
    }

    /**
     * Converts invalid request-body fields into an HTTP 400 response.
     *
     * @param exception validation exception raised by MVC argument binding
     * @return problem details without exposing implementation internals
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "One or more request fields are invalid.");
        problem.setTitle("Validation failed");
        problem.setProperty("fieldErrors", exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList());
        return problem;
    }
}
