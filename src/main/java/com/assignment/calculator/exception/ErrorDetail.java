package com.assignment.calculator.exception;

import java.time.OffsetDateTime;

public record ErrorDetail(
        String error,
        String message,
        int status,
        String path,
        OffsetDateTime timestamp
) {}

