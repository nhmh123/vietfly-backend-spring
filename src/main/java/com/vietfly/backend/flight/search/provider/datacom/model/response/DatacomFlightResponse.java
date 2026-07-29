package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class DatacomFlightResponse {
    @JsonProperty("StatusCode")
    private String statusCode;
    @JsonProperty("Success")
    private Boolean success;
    @JsonProperty("Message")
    private String message;
    @JsonProperty("RequestId")
    private Long requestId;
    @JsonProperty("Session")
    private String session;
    @JsonProperty("ListGroup")
    private List<Group> listGroup;
}
