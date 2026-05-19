package co.com.flyghtservice.api.dto;

import co.com.flyghtservice.api.validation.ValidateDataDto;
import co.com.flyghtservice.model.Flight;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;

public record FlightDto(
        String id,
        String origin,
        String destination,
        LocalDateTime departureDate,
        LocalDateTime arrivalDate,
        int capacity,
        int availableSeats) {



    public Mono<Void> validateData(){
        System.out.println("vvvv");
        return ValidateDataDto.validateString(origin, "origin", 3, 5)
                .switchIfEmpty(ValidateDataDto.validateString(destination, "destination", 3, 5))
                .switchIfEmpty(ValidateDataDto.validateDateTime(departureDate, "departureDate"))
                .switchIfEmpty(ValidateDataDto.validateDateTime(arrivalDate, "departureDate"))
                .switchIfEmpty(ValidateDataDto.validateInt(capacity, "capacity", 1))
                .switchIfEmpty(ValidateDataDto.validateInt(availableSeats, "availableSeats", 1));
    }

    public Mono<Void> validateDataUpdate(){
        return ValidateDataDto.validateString(id, "id", 32, 32)
                .switchIfEmpty(validateData());
    }

    public Mono<Flight> dtoToDomain(){
        return Mono.just(new Flight(
                null,
                origin,
                destination,
                departureDate,
                arrivalDate,
                capacity,
                availableSeats));
    }

    public static Mono<FlightDto> toDto(Flight flight){
        return Mono.just(new FlightDto(
                flight.id(),
                flight.origin(),
                flight.destination(),
                flight.departureDate(),
                flight.arrivalDate(),
                flight.capacity(),
                flight.availableSeats()
        ));
    }

    public static Flux<FlightDto> flightDtoFlux(Flight flightFlux){
        return Flux.just(flightFlux).map(f -> new FlightDto(
                f.id(),
                f.origin(),
                f.destination(),
                f.departureDate(),
                f.arrivalDate(),
                f.capacity(),
                f.availableSeats()));
    }
}
