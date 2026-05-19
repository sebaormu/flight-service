package co.com.flyghtservice.api.dto;

public record UpdateQuota(
        String id,
        String eventType,
        String fkFlight,
        int reservationAmount
) {
}
