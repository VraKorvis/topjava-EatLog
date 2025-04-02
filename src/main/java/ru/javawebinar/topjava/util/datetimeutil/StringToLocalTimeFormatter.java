package ru.javawebinar.topjava.util.datetimeutil;

import org.springframework.expression.ParseException;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class StringToLocalTimeFormatter implements Formatter<LocalTime> {
    private DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public LocalTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Time string is null or empty");
        }
        return LocalTime.parse(text, timeFormatter);
    }

    @Override
    public String print(@NonNull LocalTime localTime, @NonNull Locale locale) {
        return localTime.format(timeFormatter);
    }

    public void setPattern(String pattern) {
        this.timeFormatter = DateTimeFormatter.ofPattern(pattern);
    }

}
