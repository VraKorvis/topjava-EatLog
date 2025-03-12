package ru.javawebinar.topjava.service;

import org.junit.Test;
import org.springframework.test.context.ActiveProfiles;
import ru.javawebinar.topjava.MealTestData;
import ru.javawebinar.topjava.Profiles;
import ru.javawebinar.topjava.UserTestData;
import ru.javawebinar.topjava.model.User;

import java.util.Collections;
import java.util.List;

import static ru.javawebinar.topjava.UserTestData.*;

@ActiveProfiles(Profiles.DATAJPA)
public class DatajpaUserServiceTest extends UserServiceTest {

    @Test
    public void getWithMeals() {
        User admin = service.getWithMeals(ADMIN_ID);
        USER_MATCHER.assertMatch(admin, UserTestData.admin);
        MealTestData.MEAL_MATCHER.assertMatch(admin.getMeals(), MealTestData.adminMeal2, MealTestData.adminMeal1);
    }

    @Test
    public void getAllWithMeals() {
        List<User> all = service.getAllWithMeals();
        USER_MATCHER.assertMatch(all, admin, guest, user);
        MealTestData.MEAL_MATCHER.assertMatch(all.getFirst().getMeals(), MealTestData.adminMeal2, MealTestData.adminMeal1);
        MealTestData.MEAL_MATCHER.assertMatch(all.get(1).getMeals(), Collections.emptyList());
        MealTestData.MEAL_MATCHER.assertMatch(all.get(2).getMeals(),  MealTestData.meals);

    }
}
