package ru.javawebinar.topjava.util.datetimeutil.api;

import org.springframework.core.convert.converter.Converter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class StringLocalDateTimeConverter implements Converter<String, LocalDate>  {

    private DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE;

    @Override
    public LocalDate convert(String source) {
        return !source.isEmpty() ? LocalDate.parse(source, formatter) : null;
    }

    public void setFormat(String format) {
        this.formatter = DateTimeFormatter.ofPattern(format);
    }

    public String getFormat() {
        return formatter.toString();
    }
}
