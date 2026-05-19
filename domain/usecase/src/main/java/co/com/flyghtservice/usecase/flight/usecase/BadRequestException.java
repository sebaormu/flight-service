package co.com.flyghtservice.usecase.flight.usecase;

public class BadRequestException extends RuntimeException{

    public BadRequestException(String message) {
        super(message);
    }

}