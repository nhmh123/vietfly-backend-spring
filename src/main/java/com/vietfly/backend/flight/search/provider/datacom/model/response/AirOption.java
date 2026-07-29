package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class AirOption {
    @JsonProperty("Leg")
    private Integer leg;
    @JsonProperty("Itinerary")
    private Integer itinerary;
    @JsonProperty("Airline")
    private String airline;
    @JsonProperty("System")
    private String system;
    @JsonProperty("Source")
    private String source;
    @JsonProperty("Remark")
    private String remark;
    @JsonProperty("ListFlightOption")
    private List<FlightOption> listFlightOption;
}
