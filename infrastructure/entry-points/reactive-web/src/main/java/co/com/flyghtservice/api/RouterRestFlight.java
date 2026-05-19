package co.com.flyghtservice.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RequestPredicates.PUT;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;



@Configuration
public class RouterRestFlight {
    @Bean
    public RouterFunction<ServerResponse> routerFunction(HandlerFlight handler) {
        return route(POST("/crear-vuelo"), handler::createFlight)
                .and(route(GET("/consultar-vuelos"), handler::getFight))
                .and(route(PUT("/actualizar-vuelo"), handler::updateQuota));
    }
}
