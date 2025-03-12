package ru.javawebinar.topjava.service;

import org.junit.Test;
import org.springframework.test.context.ActiveProfiles;
import ru.javawebinar.topjava.Profiles;
import ru.javawebinar.topjava.UserTestData;
import ru.javawebinar.topjava.model.Meal;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static ru.javawebinar.topjava.MealTestData.MEAL_MATCHER;
import static ru.javawebinar.topjava.MealTestData.meals;
import static ru.javawebinar.topjava.UserTestData.USER_ID;

@ActiveProfiles(Profiles.DATAJPA)
public class DatajpaMealServiceTest extends MealServiceTest{

    @Test
    public void getAllWithUser() {
        List<Meal> actual = service.getAllWithUser(USER_ID);
        MEAL_MATCHER.assertMatch(actual, meals);
        assertEquals(actual.getFirst().getUser().getId(), UserTestData.user.getId());
        assertEquals(actual.getFirst().getUser().getEmail(), UserTestData.user.getEmail());
    }

    @Test
    public void getWithUser() {
        List<Meal> actual = service.getAllWithUser(USER_ID);
        actual.forEach( m -> assertNotNull(m.getUser()));
    }

}
