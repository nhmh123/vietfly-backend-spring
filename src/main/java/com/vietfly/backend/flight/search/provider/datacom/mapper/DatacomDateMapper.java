package com.vietfly.backend.flight.search.provider.datacom.mapper;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DatacomDateMapper {
    private static final DateTimeFormatter DATACOM = DateTimeFormatter.ofPattern("ddMMyyyy");

    public static LocalDate toLocalDate(String value){
        return LocalDate.parse(value,DATACOM);
    }
}
