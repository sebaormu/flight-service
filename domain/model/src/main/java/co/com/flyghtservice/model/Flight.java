package co.com.flyghtservice.model;

import java.time.LocalDateTime;

public record Flight(
        String id,
        String origin,
        String destination,
        LocalDateTime departureDate,
        LocalDateTime arrivalDate,
        int capacity,
        int availableSeats) { }
