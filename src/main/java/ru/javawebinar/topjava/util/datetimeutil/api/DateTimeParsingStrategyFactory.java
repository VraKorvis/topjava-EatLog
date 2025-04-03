package ru.javawebinar.topjava.util.datetimeutil.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DateTimeParsingStrategyFactory {

    private List<DateTimeParsingStrategy> strategies;

    public DateTimeParsingStrategy getStrategy(String text) {
        if (strategies == null || strategies.isEmpty()) {
            throw new IllegalStateException("No date parsing strategies found!");
        }

        return strategies.stream()
                .filter(strategy -> strategy.supports(text))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unknown date format: " + text));
    }

    @Autowired
    public void setStrategies(List<DateTimeParsingStrategy> strategies) {
        this.strategies = strategies;
    }
}
