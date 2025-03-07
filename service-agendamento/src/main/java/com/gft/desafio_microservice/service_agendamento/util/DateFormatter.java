package com.gft.desafio_microservice.service_agendamento.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateFormatter {
    public static LocalDateTime convertToLocalDateTime(String data) {
        return LocalDateTime.parse(data, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public static String convertToString(LocalDateTime data) {
        if (data == null) {
            return "Sem data definida";
        }
        return data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy às HH:mm"));
    }

}
