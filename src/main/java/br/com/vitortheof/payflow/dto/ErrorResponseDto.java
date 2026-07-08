package br.com.vitortheof.payflow.dto;

import java.time.LocalDateTime;

public record ErrorResponseDto(LocalDateTime timestamp,
                               int status,
                               String message,
                               String field) {
}
