package com.vietfly.backend.flight.search.provider.datacom.mapper;

import com.vietfly.backend.flight.search.dto.request.SearchFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.model.request.DatacomFlightRequest;
import com.vietfly.backend.flight.search.provider.datacom.model.request.Option;
import com.vietfly.backend.flight.search.provider.datacom.model.request.Route;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DatacomRequestMapper {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("ddMMyyyy");

    public static DatacomFlightRequest mapToDatacom(SearchFlightRequest appRequest){
        DatacomFlightRequest providerRequest = new DatacomFlightRequest();

        providerRequest.setSystem("VN");
        providerRequest.setAdt(appRequest.adults());
        providerRequest.setChd(appRequest.children());
        providerRequest.setInf(appRequest.infants());

        List<Route> listGroup = new ArrayList<>();

        Route outbound = new Route();
        outbound.setLeg(0);
        outbound.setStartPoint(appRequest.origin());
        outbound.setEndPoint(appRequest.destination());
        outbound.setDepartDate(appRequest.departureDate().format(DATE_FORMATTER));
        listGroup.add(outbound);

        if("round-trip".equals(appRequest.tripType()) && appRequest.returnDate() != null){
            Route inbound = new Route();
            inbound.setLeg(1);
            inbound.setStartPoint(appRequest.destination());
            inbound.setEndPoint(appRequest.origin());
            inbound.setDepartDate(appRequest.returnDate().format(DATE_FORMATTER));
            listGroup.add(inbound);
        };

        providerRequest.setListRoute(listGroup);

        Option option = new Option();
        providerRequest.setOption(option);

        return providerRequest;
    }
}
