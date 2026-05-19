package co.com.flyghtservice.api.dto;

import co.com.flyghtservice.api.validation.ValidateDataDto;
import co.com.flyghtservice.model.UpdateQuota;
import reactor.core.publisher.Mono;

public record UpdateQuotaDto(
        String id,
        int quouta
) {

    public Mono<Void> validateUpdate(){
        System.out.println("valiadte");
        return ValidateDataDto.validateUUID(id, "id")
                .switchIfEmpty(ValidateDataDto.validateInt(quouta, "quota", 1));
    }

    public Mono<UpdateQuota> toDomain(){
        return Mono.just(new UpdateQuota(
                id,
                quouta
        ));
    }
}
