package com.vietfly.backend.flight.search.provider.datacom.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class DatacomFlightRequest {
    private String system;
    @JsonProperty("ListRoute")
    private List<Route> listRoute;
    private int adt;
    private int chd;
    private int inf;
    private Option option;
}
