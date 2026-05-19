package co.com.flyghtservice.r2dbc;

import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.repository.query.ReactiveQueryByExampleExecutor;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public interface MyReactiveRepository extends ReactiveCrudRepository<FlightEntity, UUID>, ReactiveQueryByExampleExecutor<FlightEntity> {


    @Query(
            value = "UPDATE flight SET available_seats = :available_seats WHERE ID = :id")
    Mono<Void> updateStatus(@Param("id") UUID id, @Param("available_seats") int quota);
}
