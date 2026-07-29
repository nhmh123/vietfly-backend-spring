package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class FlightOption {
    @JsonProperty("OptionId")
    private Integer optionId;
    @JsonProperty("ListFlight")
    private List<FlightDetail> listFlight;
    @JsonProperty("ListFareOption")
    private List<FareOption> listFareOption;
}