package com.vietfly.backend.flight.search.provider.datacom.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Route {
    @JsonProperty("Leg")
    private int leg;

    @JsonProperty("StartPoint")
    private String startPoint;

    @JsonProperty("EndPoint")
    private String endPoint;

    @JsonProperty("DepartDate")
    private String departDate;
}
