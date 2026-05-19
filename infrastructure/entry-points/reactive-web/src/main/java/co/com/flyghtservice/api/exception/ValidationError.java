package co.com.flyghtservice.api.exception;

public record ValidationError(
        String message,
        String code
) { }
