package com.danhnlc.exception;

public record ApiErrorResponse(
        String timestamp,
        int status,
        String message,
        String path) {
}
