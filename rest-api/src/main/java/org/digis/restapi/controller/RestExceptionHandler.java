package org.digis.restapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Обработка ошибок, которые возникают при некорректных входных данных.
 */
@RestControllerAdvice
public class RestExceptionHandler {

    /**
     * Преобразует ошибку некорректного входного значения в ответ
     * {@code 400 Bad Request} с описанием причины.
     *
     * @param exception исключение с описанием ошибки
     * @return ответ {@code ProblemDetail}
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(IllegalArgumentException exception) {
        ProblemDetail body = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, exception.getMessage());
        return ResponseEntity.badRequest().body(body);
    }
}
