package ru.javawebinar.topjava.util.datetimeutil;

import org.springframework.core.convert.converter.Converter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class StringToLocalTimeConverter implements Converter<String, LocalTime> {
    private DateTimeFormatter formatter = DateTimeFormatter.ISO_TIME;

    @Override
    public LocalTime convert(String source) {
        return !source.isEmpty() ? LocalTime.parse(source, formatter) : null;
    }

    public void setFormat(String format) {
        this.formatter = DateTimeFormatter.ofPattern(format);
    }

    public String getFormat() {
        return formatter.toString();
    }
}
