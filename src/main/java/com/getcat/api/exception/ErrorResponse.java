package com.getcat.api.exception;

import lombok.Builder;
import lombok.Data;


import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ErrorResponse {
    private Integer status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> errors;
}
