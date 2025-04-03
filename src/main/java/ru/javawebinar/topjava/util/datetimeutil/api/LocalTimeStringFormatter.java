package ru.javawebinar.topjava.util.datetimeutil.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.expression.ParseException;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

@Component
public class LocalTimeStringFormatter implements DateTimeParsingStrategy {

    private final Logger log = LoggerFactory.getLogger(LocalTimeStringFormatter.class);
    private DateTimeFormatter localTimeFormatter = DateTimeFormatter.ISO_LOCAL_TIME;

    @Override
    @NonNull
    public LocalDateTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Date string is null or empty");
        }
        try {
            return LocalDateTime.of(LocalDate.now(), LocalTime.parse(text, localTimeFormatter));
        } catch (DateTimeParseException e) {
            log.error("\nParsing date: text {}\n", text, e);
            throw new ParseException(0, "Invalid date format: " + text, e);
        }
    }

    @Override
    @NonNull
    public String print(@NonNull LocalDateTime localDateTime, @NonNull Locale locale) {
        return localDateTime.format(localTimeFormatter);
    }

    public void setPattern(String pattern) {
        this.localTimeFormatter = DateTimeFormatter.ofPattern(pattern);
    }

    @Override
    public boolean supports(String source) {
        return source.matches(RegexConst.LOCAL_TIME);
    }
}
