package ru.javawebinar.topjava.util.datetimeutil.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ParseException;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.Locale;

@Component
public class UniversalDateTimeFormatter implements Formatter<LocalDateTime> {

    private static final Logger log = LoggerFactory.getLogger(UniversalDateTimeFormatter.class);

    private final DateTimeParsingStrategyFactory strategyFactory;

    @Autowired
    public UniversalDateTimeFormatter(DateTimeParsingStrategyFactory strategyFactory) {
        this.strategyFactory = strategyFactory;
    }

    @Override
    @NonNull
    public LocalDateTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        try {
            return strategyFactory.getStrategy(text).parse(text, locale);
        } catch (DateTimeParseException | java.text.ParseException e) {
            log.error("Failed to parse date: {}", text, e);
            throw new IllegalArgumentException("Invalid date format: " + text + ". Expected format: yyyy-MM-dd'T'HH:mm:ss or yyyy-MM-dd'T'HH:mm", e);
        }
    }

    @Override
    @NonNull
    public String print(LocalDateTime localDateTime, @NonNull Locale locale) {
        return strategyFactory.getStrategy(localDateTime.toString()).print(localDateTime, locale);
    }

}
