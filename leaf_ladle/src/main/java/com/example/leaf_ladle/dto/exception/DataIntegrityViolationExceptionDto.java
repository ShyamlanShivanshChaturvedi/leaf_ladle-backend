package com.example.leaf_ladle.dto.exception;

import lombok.*;
import org.springframework.http.HttpStatusCode;

import java.time.Instant;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DataIntegrityViolationExceptionDto {
    private Instant timestamp;
    private HttpStatusCode statusCode;
    private String error;
    private String path;
    private String message;
}
