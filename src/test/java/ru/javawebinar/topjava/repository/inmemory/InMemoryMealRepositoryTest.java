package ru.javawebinar.topjava.repository.inmemory;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.bridge.SLF4JBridgeHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringRunner;
import ru.javawebinar.topjava.MealTestData;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.util.ConfigConst;

import java.util.List;

@ContextConfiguration({
        ConfigConst.SPRING_APP_TESTS_CONFIG,
        ConfigConst.SPRING_DB_CONFIG
})
@RunWith(SpringRunner.class)
public class InMemoryMealRepositoryTest {

    static {
        // Only for postgres driver logging
        // It uses java.util.logging and logged via jul-to-slf4j bridge
        SLF4JBridgeHandler.install();
    }

    @Autowired
    @Qualifier("inmemoryMealRepository")
    private InMemoryMealRepository repository;

    @Before
    public void setup() {
        repository.init();
    }

    @Test
    public void save() {
        Meal created = repository.save(MealTestData.getNew(), MealTestData.USER);
        Integer id = created.getId();
        Meal newMeal = MealTestData.getNew();
        newMeal.setId(id);
        MealTestData.assertEquals(created, newMeal);
        MealTestData.assertEquals(repository.get(id, MealTestData.USER), newMeal);
    }

    @Test
    public void delete() {
        repository.delete(MealTestData.MEAL_1_ID, MealTestData.USER);
        Assert.assertNull(repository.get(MealTestData.MEAL_1_ID, MealTestData.USER));
    }

    @Test
    public void get() {
        MealTestData.assertEquals(repository.get(100008, MealTestData.ADMIN), MealTestData.ADMIN_MEAL_1);
    }

    @Test
    public void getNotFound() {
        Assert.assertNull(repository.get(MealTestData.MEAL_1_ID, MealTestData.ADMIN));
    }

    @Test
    public void getBetweenHalfOpen() {
        List<Meal> actual = repository.getBetweenHalfOpen(MealTestData.firstDate, MealTestData.secondDate, MealTestData.ADMIN);
        MealTestData.assertEquals(actual, MealTestData.ADMIN_MEAL_2, MealTestData.ADMIN_MEAL_1);
    }

    @Test
    public void getAll() {
        List<Meal> actual = repository.getAll(MealTestData.ADMIN);
        MealTestData.assertEquals(actual, MealTestData.ADMIN_MEAL_2, MealTestData.ADMIN_MEAL_1 );
    }
}