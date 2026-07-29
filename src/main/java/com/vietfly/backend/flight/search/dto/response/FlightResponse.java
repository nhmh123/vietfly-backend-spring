package com.vietfly.backend.flight.search.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class FlightResponse {
    Integer optionId;
    String airline;
    String flightNumber;
    String origin;
    String destination;
    String departureDate;
    String arrivalDate;
    Integer duration;
    Integer stopNum;
    String fareClass;
    String cabinName;
    Integer availability;
    Boolean refundable;
    Long totalFare;
    String currency;
}
