package br.com.vitortheof.payflow.exception;

import br.com.vitortheof.payflow.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(AccountNotFoundException.class)
  public ResponseEntity<ErrorResponseDto> handleAccountNotFound(
          AccountNotFoundException ex) {

    ErrorResponseDto error = new ErrorResponseDto(
            LocalDateTime.now(),
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            null
    );

    return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(error);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ErrorResponseDto> handleValidation(
          MethodArgumentNotValidException ex) {

    String field = ex.getBindingResult()
            .getFieldError()
            .getField();

    String message = ex.getBindingResult()
            .getFieldError()
            .getDefaultMessage();

    ErrorResponseDto error = new ErrorResponseDto(
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value(),
            message,
            field
    );

    return ResponseEntity.badRequest()
            .body(error);
  }
}