package com.vietfly.backend.flight.search.provider.datacom.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class FareOption {

    @JsonProperty("OptionId")
    private Integer optionId;

    @JsonProperty("FareClass")
    private String fareClass;

    @JsonProperty("FareBasis")
    private String fareBasis;

    @JsonProperty("FareFamily")
    private String fareFamily;

    @JsonProperty("CabinCode")
    private String cabinCode;

    @JsonProperty("CabinName")
    private String cabinName;

    @JsonProperty("Refundable")
    private Boolean refundable;

    @JsonProperty("Availability")
    private Integer availability;

    @JsonProperty("Unavailable")
    private Boolean unavailable;

    @JsonProperty("ExpiryDate")
    private String expiryDate;

    @JsonProperty("BaseFare")
    private Double baseFare;

    @JsonProperty("BaseFareOrigin")
    private Double baseFareOrigin;

    @JsonProperty("PriceAdt")
    private Double priceAdt;

    @JsonProperty("PriceAdtOrigin")
    private Double priceAdtOrigin;

    @JsonProperty("NetFare")
    private Double netFare;

    @JsonProperty("NetFareOrigin")
    private Double netFareOrigin;

    @JsonProperty("TotalFare")
    private Double totalFare;

    @JsonProperty("TotalFareOrigin")
    private Double totalFareOrigin;

    @JsonProperty("Currency")
    private String currency;

    @JsonProperty("Airline")
    private String airline;

    @JsonProperty("System")
    private String system;

    @JsonProperty("ListFarePax")
    private List<FarePax> listFarePax;

    @JsonProperty("ListFareItem")
    private List<FareItem> listFareItem;

    @JsonProperty("ListTaxDetail")
    private List<TaxDetail> listTaxDetail;

    @JsonProperty("ListFareInfo")
    private List<FareInfo> listFareInfo;
}
