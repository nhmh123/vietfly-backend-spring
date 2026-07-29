package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record FareItem(
        @JsonProperty("Code")
        String code,          // BF, TAX, ...

        @JsonProperty("Amount")
        Double amount,

        @JsonProperty("Name")
        String name           // "Base Fare", "Taxes & Fees"
) {
}
