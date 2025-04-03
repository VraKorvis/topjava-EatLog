package ru.javawebinar.topjava.util.datetimeutil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.AnnotationFormatterFactory;
import org.springframework.format.Formatter;
import org.springframework.format.Parser;
import org.springframework.format.Printer;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class CustomDateTimeFormatAnnotationFormatterFactory implements AnnotationFormatterFactory<CustomDateTimeFormatter> {


    private final LocalDateToLocalDateTimeFormatter localDateFormatter;
    private final LocalTimeToLocalDateTimeFormatter localTimeFormatter;
    private final LocalDateTimeToLocalDateTimeFormatter localDateTimeFormatter;

    @Autowired
    public CustomDateTimeFormatAnnotationFormatterFactory(
            LocalDateToLocalDateTimeFormatter localDateFormatter,
            LocalTimeToLocalDateTimeFormatter localTimeFormatter,
            LocalDateTimeToLocalDateTimeFormatter localDateTimeFormatter) {
        this.localDateFormatter = localDateFormatter;
        this.localTimeFormatter = localTimeFormatter;
        this.localDateTimeFormatter = localDateTimeFormatter;
    }
    @Override
    public Set<Class<?>> getFieldTypes() {
        return new HashSet<>(List.of(LocalDate.class, LocalTime.class, LocalDateTime.class));
    }

    @Override
    public Printer<?> getPrinter(CustomDateTimeFormatter annotation, Class<?> fieldType) {
        return getFormatter(annotation, fieldType);
    }

    @Override
    public Parser<?> getParser(CustomDateTimeFormatter annotation, Class<?> fieldType) {
        return getFormatter(annotation, fieldType);
    }

    private Formatter<?> getFormatter(CustomDateTimeFormatter annotation, Class<?> fieldType) {
        switch (annotation.type()) {
            case DATE -> {
                return localDateFormatter;
            }
            case TIME -> {
                return localTimeFormatter;
            }
            case DATETIME -> {
                return localDateTimeFormatter;
            }
        }
        return null;
    }
}
