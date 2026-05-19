package co.com.flyghtservice.api.consumers;

import co.com.flyghtservice.api.dto.UpdateQuota;
import co.com.flyghtservice.usecase.flight.usecase.FlightUseCase;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
public class ConsumerDelete {

    private final FlightUseCase useCase;
    private final ObjectMapper objectMapper;

    public ConsumerDelete(FlightUseCase useCase, ObjectMapper objectMapper) {
        this.useCase = useCase;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = "booking.queue")
    public void handle(String message){
        UpdateQuota updateQuota = objectMapper.readValue(message, UpdateQuota.class);
        System.out.println(updateQuota.fkFlight());
        useCase.updateQuota(updateQuota.fkFlight(), updateQuota.reservationAmount());
    }
}
