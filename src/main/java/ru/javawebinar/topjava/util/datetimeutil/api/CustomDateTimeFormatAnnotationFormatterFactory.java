package ru.javawebinar.topjava.util.datetimeutil.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.AnnotationFormatterFactory;
import org.springframework.format.Formatter;
import org.springframework.format.Parser;
import org.springframework.format.Printer;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Component
public class CustomDateTimeFormatAnnotationFormatterFactory implements AnnotationFormatterFactory<CustomDateTimeFormatter> {

    private final UniversalDateTimeFormatter universalDateTimeFormatter;

    @Autowired
    public CustomDateTimeFormatAnnotationFormatterFactory(UniversalDateTimeFormatter universalDateTimeFormatter) {
        this.universalDateTimeFormatter = universalDateTimeFormatter;
    }
    @Override
    @NonNull
    public Set<Class<?>> getFieldTypes() {
        return new HashSet<>(List.of(LocalDate.class, LocalTime.class, LocalDateTime.class));
    }

    @Override
    @NonNull
    public Printer<?> getPrinter(@NonNull CustomDateTimeFormatter annotation, @NonNull Class<?> fieldType) {
        return Objects.requireNonNull(getFormatter(annotation, fieldType));
    }

    @Override
    @NonNull
    public Parser<?> getParser(@NonNull CustomDateTimeFormatter annotation, @NonNull Class<?> fieldType) {
        return Objects.requireNonNull(getFormatter(annotation, fieldType));
    }

    private Formatter<?> getFormatter(CustomDateTimeFormatter annotation, Class<?> fieldType) {
        switch (annotation.type()) {
            case DATE, DATETIME, TIME, UNIVERSAL -> {
                return universalDateTimeFormatter;
            }
        }
        return null;
    }
}
