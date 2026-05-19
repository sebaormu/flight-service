package co.com.flyghtservice.api.validation;

import co.com.flyghtservice.api.exception.BadRequestException;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.UUID;

public class ValidateDataDto {

    private static final String ERROR_STRING = "Error al ingresar el dato %s, max size %s, min size %s ";
    private static final String ERROR_DATETIME = "Error en el dato %s, fecha incorrecta";
    private static final String ERROR_INT = "Error en el dato %s, el número debe ser mayor o igual a %s";
    private static  final String ERROR_INT_EMPTY = "Error al ingresar el dato %s, no debe ser null";
    private static final String ERROR_UUID = "El dato %s no tiene el formato correctamente";

    public static Mono<Void> validateString(String data, String field, int minSize, int maxSize){
        return Mono.just(data)
                .filter(d -> d.length() >= minSize && d.length() <= maxSize )
                .switchIfEmpty(Mono.error(new BadRequestException(String.format(ERROR_STRING, field, maxSize, minSize))))
                .then();
    }

    public static Mono<Void> validateDateTime(LocalDateTime data, String field){
        return Mono.just(data)
                .flatMap(d -> d.isBefore(LocalDateTime.now())
                        ? Mono.error(new BadRequestException(String.format(ERROR_DATETIME, field)))
                        : Mono.empty()
                );
    }

    public static Mono<Void> validateInt(int data, String field, int minSize){
        return Mono.justOrEmpty(data)
                .switchIfEmpty(Mono.error(new BadRequestException(String.format(ERROR_INT_EMPTY, field))))
                .filter(d -> d >= minSize)
                .switchIfEmpty(Mono.error(new BadRequestException(String.format(ERROR_INT, field, minSize))))
                .then();
    }

    public static Mono<Void> validateUUID(String uuid, String field){
        return Mono.just(uuid)
                .map(UUID::fromString)
                .onErrorResume(e -> Mono.error(new BadRequestException(String.format(ERROR_UUID, field))))
                .then();
    }
}
