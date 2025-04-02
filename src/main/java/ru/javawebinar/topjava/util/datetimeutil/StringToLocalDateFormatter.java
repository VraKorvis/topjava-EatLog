package ru.javawebinar.topjava.util.datetimeutil;

import org.springframework.expression.ParseException;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class StringToLocalDateFormatter implements Formatter<LocalDate> {
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public LocalDate parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Date string is null or empty");
        }
        return LocalDate.parse(text, dateFormatter);
    }

    @Override
    public String print(@NonNull LocalDate localDate, @NonNull Locale locale) {
        return localDate.format(dateFormatter);
    }

    public void setPattern(String pattern) {
        this.dateFormatter = DateTimeFormatter.ofPattern(pattern);
    }
}
