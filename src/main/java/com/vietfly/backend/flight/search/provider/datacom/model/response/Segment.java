package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Segment {
    @JsonProperty("Leg")
    private Integer leg;
    @JsonProperty("SegmentId")
    private String segmentId;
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
    @JsonProperty("StartTerminal")
    private String startTerminal;
    @JsonProperty("EndTerminal")
    private String endTerminal;
    @JsonProperty("FlightNumber")
    private String flightNumber;
    @JsonProperty("Equipment")
    private String equipment;
    @JsonProperty("FareClass")
    private String fareClass;
    @JsonProperty("FareBasis")
    private String fareBasis;
    @JsonProperty("Duration")
    private Integer duration;
    @JsonProperty("HasStop")
    private Boolean hasStop;
    @JsonProperty("StopPoint")
    private String stopPoint;
    @JsonProperty("StopTime")
    private Double stopTime;
}
