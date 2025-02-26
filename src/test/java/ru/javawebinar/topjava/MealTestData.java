package ru.javawebinar.topjava;

import ru.javawebinar.topjava.model.Meal;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

public class MealTestData {

    public static final int USER = 100000;
    public static final int ADMIN = 100001;
    public static final int MEAL_1_ID = 100003;
    public static final int MEAL_2_ID = 100004;
    public static final int MEAL_3_ID = 100005;

    public static final Meal meal1 = new Meal(MEAL_1_ID, LocalDateTime.of(2023, Month.OCTOBER, 1, 8, 0), "Завтрак", 500);
    public static final Meal meal2 = new Meal(MEAL_2_ID, LocalDateTime.of(2023, Month.NOVEMBER, 12, 13, 0), "Обед", 800);
    public static final Meal meal3 = new Meal(MEAL_3_ID, LocalDateTime.of(2023, Month.DECEMBER, 24, 20, 0), "Ужин", 600);

    // test filter bu dateTime
    public static final Meal ADMIN_MEAL_1 = new Meal(100008, LocalDateTime.of(2015, Month.JUNE, 1, 14, 0), "Админ ланч", 510);
    public static final Meal ADMIN_MEAL_2 = new Meal(100009, LocalDateTime.of(2015, Month.JUNE, 5, 21, 0), "Админ ужин", 1500);
    public static final LocalDateTime firstDate = LocalDateTime.of(2015, Month.MAY, 01, 00, 00);
    public static final LocalDateTime secondDate = LocalDateTime.of(2015, Month.JUNE, 07, 0,0);


    public static Meal getUpdated() {
        Meal updated = new Meal(meal1);
        updated.setDateTime(LocalDateTime.of(2023, Month.OCTOBER, 1, 8, 0));
        updated.setCalories(496);
        updated.setDescription("updated description");
        return updated;
    }

    public static Meal getNew() {
        return new Meal(null, LocalDateTime.of(2025, Month.JANUARY, 1, 5, 35), "Завтрак", 500);
    }

    public static void assertEquals(Meal actual, Meal expected) {
        assertThat(actual).usingRecursiveComparison().ignoringFields("id").isEqualTo(expected);
    }

    public static void assertEquals(Iterable<Meal> actual, Meal... expected) {
        assertThat(actual).usingRecursiveComparison().ignoringFields("id").isEqualTo(Arrays.asList(expected));
    }

}
