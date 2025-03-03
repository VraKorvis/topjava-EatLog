package ru.javawebinar.topjava.util;

import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.javawebinar.topjava.repository.inmemory.InMemoryMealRepository;

import java.util.HashMap;
import java.util.Map;

public class SummaryLoggingRule extends TestWatcher {

    private static final Logger log = LoggerFactory.getLogger(InMemoryMealRepository.class);

    private Map<String, Long> testTimes = new HashMap<>();

    @Override
    protected void succeeded(Description description) {
        long startTime = System.currentTimeMillis();
        testTimes.put(description.getMethodName(), startTime);
    }

    @Override
    protected void failed(Throwable e, Description description) {
        long endTime = System.currentTimeMillis();
        testTimes.put(description.getMethodName(), endTime - testTimes.get(description.getMethodName()));
    }

    @Override
    protected void finished(Description description) {
        super.finished(description);
        log.info("Сводка по времени выполнения тестов:");
        for (Map.Entry<String, Long> entry : testTimes.entrySet()) {
            log.info(entry.getKey() + " - " + entry.getValue() + " мс");
        }
    }
}
