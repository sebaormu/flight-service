package co.com.flyghtservice.usecase.flight.gateway;

import co.com.flyghtservice.model.Flight;
import co.com.flyghtservice.model.UpdateQuota;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface FlightRepository {
    Mono<Flight> createFlight(Flight flight);
    Flux<Flight> getAllFlight();
    Mono<Void> updateQuota(String id, int total);
    Mono<Flight> getById(String id);
}
