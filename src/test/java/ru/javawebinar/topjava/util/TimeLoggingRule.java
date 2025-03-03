package ru.javawebinar.topjava.util;

import org.junit.rules.TestRule;
import org.junit.runner.Description;
import org.junit.runners.model.Statement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.javawebinar.topjava.repository.inmemory.InMemoryMealRepository;

public class TimeLoggingRule implements TestRule {

    private static final Logger log = LoggerFactory.getLogger(InMemoryMealRepository.class);

    /**
     * Modifies the method-running {@link Statement} to implement this
     * test-running rule.
     *
     * @param base        The {@link Statement} to be modified
     * @param description A {@link Description} of the test implemented in {@code base}
     * @return a new statement, which may be the same as {@code base},
     * a wrapper around {@code base}, or a completely new Statement.
     */
    @Override
    public Statement apply(Statement base, Description description) {
        return new Statement() {
            @Override
            public void evaluate() throws Throwable {
                long startTime = System.currentTimeMillis();
                try {
                    base.evaluate();
                } finally {
                    long endTime = System.currentTimeMillis();
                    log.info("Тест " + description.getMethodName() + " выполнен за " + (endTime - startTime) + " мс");
                }
            }
        };
    }


}

