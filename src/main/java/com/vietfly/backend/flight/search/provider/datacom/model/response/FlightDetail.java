package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class FlightDetail {
    @JsonProperty("Leg")
    private Integer leg;
    @JsonProperty("FlightId")
    private String flightId;
    @JsonProperty("Airline")
    private String airline;
    @JsonProperty("Operator")
    private String operator;
    @JsonProperty("StartPoint")
    private String startPoint;
    @JsonProperty("EndPoint")
    private String endPoint;
    @JsonProperty("StartDate")
    private String startDate;
    @JsonProperty("EndDate")
    private String endDate;
    @JsonProperty("DepartDate")
    private String departDate;
    @JsonProperty("ArriveDate")
    private String arriveDate;
    @JsonProperty("FlightNumber")
    private String flightNumber;
    @JsonProperty("StopNum")
    private Integer stopNum;
    @JsonProperty("Duration")
    private Integer duration;
    @JsonProperty("ListSegment")
    private List<Segment> listSegment;
}

