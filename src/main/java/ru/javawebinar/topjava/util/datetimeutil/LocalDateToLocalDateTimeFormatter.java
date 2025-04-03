package ru.javawebinar.topjava.util.datetimeutil;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.expression.ParseException;
import org.springframework.format.Formatter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Component
public class LocalDateToLocalDateTimeFormatter implements Formatter<LocalDateTime> {
    private final Logger log = LoggerFactory.getLogger(LocalDateToLocalDateTimeFormatter.class);

    private DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public LocalDateTime parse(@NonNull String text, @NonNull Locale locale) throws ParseException {
        if (text.isBlank()) {
            throw new ParseException(0, "Date string is null or empty");
        }
        LocalDate localDate = LocalDate.parse(text, dateTimeFormatter);

        LocalDateTime localDateTime = localDate.atStartOfDay();
        log.info("\nParsing date: text {} localDate {}  localDateTime{}\n", text, localDate, localDateTime );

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
