package co.com.flyghtservice.config;

import co.com.flyghtservice.usecase.flight.gateway.FlightRepository;
import co.com.flyghtservice.usecase.flight.usecase.FlightUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
public class UseCasesConfig {

    @Bean
    public FlightUseCase flightUseCase(FlightRepository flightRepository){
        return new FlightUseCase(flightRepository);
    }
}
