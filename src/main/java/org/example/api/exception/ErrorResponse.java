package org.example.api.exception;

import java.time.Instant;

public record ErrorResponse(Instant timestamp, String error, int status, String path) {}
