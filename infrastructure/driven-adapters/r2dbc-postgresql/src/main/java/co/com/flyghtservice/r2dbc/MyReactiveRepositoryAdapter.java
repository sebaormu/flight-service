package co.com.flyghtservice.r2dbc;

import co.com.flyghtservice.model.Flight;
import co.com.flyghtservice.model.UpdateQuota;
import co.com.flyghtservice.r2dbc.helper.ReactiveAdapterOperations;
import co.com.flyghtservice.usecase.flight.gateway.FlightRepository;
import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.UUID;

@Repository
public class MyReactiveRepositoryAdapter extends ReactiveAdapterOperations<Flight, FlightEntity, UUID,
        MyReactiveRepository> implements FlightRepository {

    public MyReactiveRepositoryAdapter(MyReactiveRepository repository, ObjectMapper mapper) {
        super(repository, mapper, d -> mapper.map(d, Flight.class));
    }

    @Override
    public Mono<Flight> createFlight(Flight flight) {
        return toEntity(flight)
                .flatMap(this::saveData)
                .flatMap(this::toDomain);
    }

    @Override
    public Flux<Flight> getAllFlight() {
        return repository.findAll()
                .map(flight ->{
                    return new Flight(
                            flight.getId().toString(),
                            flight.getOrigin(),
                            flight.getDestination(),
                            flight.getDepartureDate(),
                            flight.getArrivalDate(),
                            flight.getCapacity(),
                            flight.getAvailableSeats());
                });
    }

    @Override
    public Mono<Void> updateQuota(String id, int total) {
        System.out.println("total "+ total);
        return repository.updateStatus(UUID.fromString(id), total);
    }

    @Override
    public Mono<Flight> getById(String id) {
        return repository.findById(UUID.fromString(id))
                .flatMap(this::toDomain);
    }

    public Mono<Flight> toDomain(FlightEntity flight) {
        return Mono.just(new Flight(
                flight.getId().toString(),
                flight.getOrigin(),
                flight.getDestination(),
                flight.getDepartureDate(),
                flight.getArrivalDate(),
                flight.getCapacity(),
                flight.getAvailableSeats()
        ));
    }

    public Mono<FlightEntity> toEntity(Flight flight) {
        return Mono.fromSupplier(() -> {
            UUID id = flight.id() != null ? UUID.fromString(flight.id()) : null;
            if (Objects.isNull(id)){
                return new FlightEntity(
                        flight.origin(),
                        flight.destination(),
                        flight.departureDate(),
                        flight.arrivalDate(),
                        flight.capacity(),
                        flight.availableSeats());
            }
            return new FlightEntity(
                    id,
                    flight.origin(),
                    flight.destination(),
                    flight.departureDate(),
                    flight.arrivalDate(),
                    flight.capacity(),
                    flight.availableSeats());
        });

    }
}
