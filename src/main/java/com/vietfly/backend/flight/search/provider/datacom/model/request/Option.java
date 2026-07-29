package com.vietfly.backend.flight.search.provider.datacom.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Option {
    @JsonProperty("DirectOnly")
    private boolean directOnly = false;

    @JsonProperty("NearByAirport")
    private boolean nearbyAirport = false;

    @JsonProperty("PreferCabin")
    private String preferCabin = "economy";

    @JsonProperty("NdcOnly")
    private boolean ndcOnly = false;

    @JsonProperty("CombineMode")
    private String combineMode = "flight";
}
