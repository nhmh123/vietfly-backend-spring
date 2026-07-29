package com.vietfly.backend.flight.search.provider.datacom.mapper;

import com.vietfly.backend.flight.search.dto.response.FlightResponse;
import com.vietfly.backend.flight.search.dto.response.SearchFlightResponse;
import com.vietfly.backend.flight.search.provider.datacom.model.response.*;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;

@Slf4j
public class DatacomResponseMapper {
    public static SearchFlightResponse mapToApplication(DatacomFlightResponse providerResponse) {
        List<FlightResponse> outboundFlights = extractFlightsByLeg(providerResponse,0);
        List<FlightResponse> inboundFlights = extractFlightsByLeg(providerResponse,1);
        return new SearchFlightResponse(providerResponse.getSession(), outboundFlights, inboundFlights);
    }

    public static List<FlightResponse> extractFlightsByLeg(DatacomFlightResponse providerResponse, int leg) {
        List<FlightResponse> flights = new ArrayList<>();
        if (providerResponse == null || providerResponse.getListGroup() == null) {
            return flights;
        }

        for (Group group : providerResponse.getListGroup()) {
            if (group.getLeg() == leg && group.getListAirOption() != null) {
                for (AirOption airOption : group.getListAirOption()) {
                    flights.addAll(extractFlightsFromAirOptions(airOption));
                }
            }
        }
        return flights;
    }

    public static List<FlightResponse> extractFlightsFromAirOptions(AirOption airOption) {
        List<FlightResponse> flights = new ArrayList<>();
        if (airOption == null || airOption.getListFlightOption() == null) {
            return flights;
        }

        for (FlightOption flightOption : airOption.getListFlightOption()) {
            flights.addAll(buildFlightResponses(airOption, flightOption));
        }

        return flights;
    }

    public static List<FlightResponse> buildFlightResponses(AirOption airOption, FlightOption flightOption) {
        List<FlightResponse> flights = new ArrayList<>();
        if (flightOption == null || flightOption.getListFlight() == null) return flights;

        FareOption fare = firstOrNull(flightOption.getListFareOption());

        for (FlightDetail flight : flightOption.getListFlight()) {
            flights.add(buildFlightResponse(flightOption, flight, fare));
        }

        return flights;
    }

    private static FlightResponse buildFlightResponse(
            FlightOption flightOption,
            FlightDetail flight,
            FareOption fare
    ) {
        return new FlightResponse(
                flightOption.getOptionId(),
                flight.getAirline(),
                flight.getFlightNumber(),
                flight.getStartPoint(),
                flight.getEndPoint(),
                flight.getDepartDate(),
                flight.getArriveDate(),
                flight.getDuration(),
                flight.getStopNum(),
                fare != null ? fare.getFareClass() : null,
                fare != null ? fare.getCabinCode() : null,
                fare != null ? fare.getAvailability() : null,
                fare != null ? fare.getRefundable() : false,
                fare != null ? fare.getTotalFare().longValue() : 0L,
                fare != null ? fare.getCurrency() : "VND"
        );
    }

    private static <T> T firstOrNull(List<T> list) {
        return (list == null || list.isEmpty()) ? null : list.get(0);
    }
}
