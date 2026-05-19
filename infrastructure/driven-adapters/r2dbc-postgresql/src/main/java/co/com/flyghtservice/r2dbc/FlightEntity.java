package co.com.flyghtservice.r2dbc;


import jakarta.persistence.Entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Table("flight")
@Entity
public class FlightEntity {

    @Id()
    private UUID id;
    @Column()
    private String origin;
    @Column()
    private String destination;
    @Column()
    private LocalDateTime departureDate;
    @Column()
    private LocalDateTime arrivalDate;
    @Column()
    private Integer capacity;
    @Column()
    private Integer availableSeats;

    public FlightEntity() {
    }

    public FlightEntity(UUID id, String origin, String destination, LocalDateTime departureDate, LocalDateTime arrivalDate, Integer capacity, Integer availableSeats) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.capacity = capacity;
        this.availableSeats = availableSeats;
    }

    public FlightEntity(String origin, String destination, LocalDateTime departureDate, LocalDateTime arrivalDate, Integer capacity, Integer availableSeats) {
        this.origin = origin;
        this.destination = destination;
        this.departureDate = departureDate;
        this.arrivalDate = arrivalDate;
        this.capacity = capacity;
        this.availableSeats = availableSeats;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDateTime getDepartureDate() {
        return departureDate;
    }

    public void setDepartureDate(LocalDateTime departureDate) {
        this.departureDate = departureDate;
    }

    public LocalDateTime getArrivalDate() {
        return arrivalDate;
    }

    public void setArrivalDate(LocalDateTime arrivalDate) {
        this.arrivalDate = arrivalDate;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public void setCapacity(Integer capacity) {
        this.capacity = capacity;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(Integer availableSeats) {
        this.availableSeats = availableSeats;
    }
}
