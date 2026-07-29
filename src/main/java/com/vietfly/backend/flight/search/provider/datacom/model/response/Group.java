package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class Group {
    @JsonProperty("Leg")
    private Integer leg;
    @JsonProperty("TripType")
    private String tripType;
    @JsonProperty("StartPoint")
    private String startPoint;
    @JsonProperty("EndPoint")
    private String endPoint;
    @JsonProperty("DepartDate")
    private String departDate;
    @JsonProperty("ListAirOption")
    private List<AirOption> listAirOption;
}
