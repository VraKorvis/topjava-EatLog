package ru.javawebinar.topjava.util.datetimeutil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.expression.ParseException;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class LocalDateTimeToLocalDateTimeFormatter implements Formatter<LocalDateTime> {
    private final Logger log = LoggerFactory.getLogger(LocalDateTimeToLocalDateTimeFormatter.class);

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
    private DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
    private DateTimeFormatter timeFormatter = DateTimeFormatter.ISO_TIME;

    @Override
    public LocalDateTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Date string is null or empty");
        }
        LocalDateTime localDateTime = LocalDateTime.parse(text, dateTimeFormatter);

        log.info("\nParsing date: text {} localDateTime{}\n", text, localDateTime );

        return localDateTime;
    }

    @Override
    public String print(@NonNull LocalDateTime localDateTime, @NonNull Locale locale) {
        return localDateTime.format(dateTimeFormatter);
    }

    public void setPattern(String pattern) {
        this.dateTimeFormatter = DateTimeFormatter.ofPattern(pattern);
    }
}
