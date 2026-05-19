package co.com.flyghtservice.api;

import co.com.flyghtservice.api.dto.FlightDto;
import co.com.flyghtservice.api.dto.UpdateQuotaDto;
import co.com.flyghtservice.usecase.flight.usecase.FlightUseCase;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class HandlerFlight {

    private final FlightUseCase flightUseCase;

    public HandlerFlight(FlightUseCase flightUseCase) {
        this.flightUseCase = flightUseCase;
    }

    public Mono<ServerResponse> createFlight(ServerRequest serverRequest){
        return serverRequest.bodyToMono(FlightDto.class)
                .flatMap(flightDto ->  flightDto
                        .validateData()
                        .thenReturn(flightDto))
                .flatMap(FlightDto::dtoToDomain)
                .flatMap(flightUseCase::createFlight)
                .flatMap(FlightDto::toDto)
                .flatMap(response -> ServerResponse.ok().bodyValue(response));
    }

    public Mono<ServerResponse> getFight(ServerRequest serverRequest) {
        return flightUseCase.getAllFlight()
                .flatMap(FlightDto::flightDtoFlux)
                .collectList()
                .flatMap(flightDto -> ServerResponse.ok().bodyValue(flightDto));
    }

    public Mono<ServerResponse> updateQuota(ServerRequest serverRequest) {
        return ServerResponse.ok().build();
        /*return serverRequest.bodyToMono(UpdateQuotaDto.class)
                .flatMap(quota -> quota
                        .validateUpdate()
                        .thenReturn(quota))
                .flatMap(UpdateQuotaDto::toDomain)
                .flatMap(flightUseCase::updateQuota)
                .then(ServerResponse.ok().build());*/

    }
}
