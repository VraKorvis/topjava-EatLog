package ru.javawebinar.topjava.service;

import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.slf4j.bridge.SLF4JBridgeHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;
import org.springframework.test.context.junit4.SpringRunner;
import ru.javawebinar.topjava.MealTestData;
import ru.javawebinar.topjava.UserTestData;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.util.ConfigConst;
import ru.javawebinar.topjava.util.exception.NotFoundException;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

import static org.junit.Assert.*;

@ContextConfiguration({
        ConfigConst.SPRING_APP_CONFIG,
        ConfigConst.SPRING_DB_CONFIG
})
@RunWith(SpringRunner.class)
@Sql(scripts = ConfigConst.POPULATE_DB, config = @SqlConfig(encoding = "UTF-8"))
public class MealServiceTest {

    static {
        // Only for postgres driver logging
        // It uses java.util.logging and logged via jul-to-slf4j bridge
        SLF4JBridgeHandler.install();
    }

    @Autowired
    private MealService service;

    @Test
    public void get() {
        MealTestData.assertEquals(MealTestData.meal1, service.get(100003, MealTestData.USER));
    }

    @Test
    public void getNotFound() {
        Assert.assertThrows(NotFoundException.class,
                () -> MealTestData.assertEquals(service.get(100003, MealTestData.ADMIN), MealTestData.meal1));
    }

    @Test
    public void delete() {
        service.delete(MealTestData.MEAL_1_ID, MealTestData.USER);
        Assert.assertThrows(NotFoundException.class,
                () -> service.get(MealTestData.MEAL_1_ID, MealTestData.USER));
    }

    @Test
    public void deleteNotFound() {
        Assert.assertThrows(NotFoundException.class,
                () -> service.delete(MealTestData.MEAL_1_ID, MealTestData.ADMIN));
    }

    @Test
    public void getBetweenInclusive() {
        LocalDate firstDate = LocalDate.of(2023, Month.NOVEMBER, 01);
        LocalDate secondDate = LocalDate.of(2023, Month.DECEMBER, 23);
        List<Meal> actual = service.getBetweenInclusive(firstDate, secondDate, UserTestData.USER_ID);
        MealTestData.assertEquals(actual, MealTestData.meal2);
    }

    @Test
    public void getAll() {
        List<Meal> actual = service.getAll(UserTestData.USER_ID);
        MealTestData.assertEquals(actual, MealTestData.meal2, MealTestData.meal1);
    }

    @Test
    public void update() {
        Meal meal = MealTestData.getUpdated();
        service.update(meal, MealTestData.USER);
        MealTestData.assertEquals(service.get(MealTestData.MEAL_1_ID, MealTestData.USER), MealTestData.getUpdated());
    }

    @Test
    public void updateNotFound() {
        Meal meal = MealTestData.getUpdated();
        Assert.assertThrows(NotFoundException.class, () -> service.update(meal, MealTestData.ADMIN));
    }

    @Test
    public void create() {
        Meal created = service.create(MealTestData.getNew(), MealTestData.USER);
        Integer id = created.getId();
        Meal newMeal = MealTestData.getNew();
        newMeal.setId(id);
        MealTestData.assertEquals(created, newMeal);
        MealTestData.assertEquals(service.get(id, MealTestData.USER), newMeal);

    }
    @Test
    public void duplicateDateCreate() {
        Meal duplicated = MealTestData.meal3;
        duplicated.setDateTime(MealTestData.meal1.getDateTime());
        duplicated.setId(null);
        assertThrows(DataAccessException.class, () ->
                service.create(duplicated, MealTestData.USER));
    }

}