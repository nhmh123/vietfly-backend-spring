package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FarePax(
        @JsonProperty("PaxType")
        String paxType,           // ADT, CHD, INF

        @JsonProperty("PaxNumb")
        Integer paxNumb,

        @JsonProperty("BaseFare")
        Double baseFare,

        @JsonProperty("BaseFareOrigin")
        Double baseFareOrigin,

        @JsonProperty("NetFare")
        Double netFare,

        @JsonProperty("NetFareOrigin")
        Double netFareOrigin,

        @JsonProperty("TotalFare")
        Double totalFare
) {
}
