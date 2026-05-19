package co.com.flyghtservice.usecase.flight.usecase;

import co.com.flyghtservice.model.Flight;
import co.com.flyghtservice.model.UpdateQuota;
import co.com.flyghtservice.usecase.flight.gateway.FlightRepository;
import lombok.extern.apachecommons.CommonsLog;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class FlightUseCase {

    private final FlightRepository flightRepository;

    public FlightUseCase(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public Mono<Flight> createFlight(Flight flight) {
        return flightRepository.createFlight(flight);
    }

    public Flux<Flight> getAllFlight(){
        return flightRepository.getAllFlight();
    }

    public Mono<Void> updateQuota(String idFlight, int reservationAmount){
        System.out.println("use case "+ idFlight + reservationAmount);
        return flightRepository.getById(idFlight)
                .switchIfEmpty(Mono.error(new BadRequestException("El vuelo no existe")))
                .map(Flight::availableSeats)
                .map(availableSeats ->  availableSeats + reservationAmount)
                .flatMap(total -> {

                    return flightRepository.updateQuota(idFlight, total).then();
                });
    }
}
