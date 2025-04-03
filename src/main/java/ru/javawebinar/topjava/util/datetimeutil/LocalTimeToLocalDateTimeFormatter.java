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
public class LocalTimeToLocalDateTimeFormatter implements Formatter<LocalDateTime> {

    private final Logger log = LoggerFactory.getLogger(LocalTimeToLocalDateTimeFormatter.class);
    private DateTimeFormatter localTimeFormatter = DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public LocalDateTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Date string is null or empty");
        }
        LocalTime localTime = LocalTime.parse(text, localTimeFormatter);
        LocalDateTime localDateTime = LocalDateTime.of(LocalDate.now(), localTime);

        log.info("Parsing date: text {} localTime {} localDateTime{}", text, localTime, localDateTime);
        return localDateTime;
    }

    @Override
    public String print(@NonNull LocalDateTime localDateTime, @NonNull Locale locale) {
        return localDateTime.format(localTimeFormatter);
    }

    public void setPattern(String pattern) {
        this.localTimeFormatter = DateTimeFormatter.ofPattern(pattern);
    }
}
