package ru.javawebinar.topjava.util.datetimeutil.api;

import org.springframework.format.Formatter;

import java.time.LocalDateTime;

public interface DateTimeParsingStrategy extends Formatter<LocalDateTime> {
    boolean supports(String text);
}
