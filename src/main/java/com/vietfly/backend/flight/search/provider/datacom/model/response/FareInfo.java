package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FareInfo(
        @JsonProperty("SegmentId")
        Integer segmentId,

        @JsonProperty("StartPoint")
        String startPoint,

        @JsonProperty("EndPoint")
        String endPoint,

        @JsonProperty("FareClass")
        String fareClass,

        @JsonProperty("FareBasis")
        String fareBasis,

        @JsonProperty("HandBaggage")
        String handBaggage,        // "01 kiện 12kg"

        @JsonProperty("FreeBaggage")
        String freeBaggage,        // "01 kiện 23kg"

        @JsonProperty("Availability")
        Integer availability
) {
}
