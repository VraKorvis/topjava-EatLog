package ru.javawebinar.topjava.DAO;

import org.slf4j.Logger;
import ru.javawebinar.topjava.model.Meal;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static org.slf4j.LoggerFactory.getLogger;

public class MealDaoInMemory implements MealDao {

    private static final Logger log = getLogger(MealDaoInMemory.class);

    private static Integer count = 0;
    private final ConcurrentMap<Integer, Meal> meals = new ConcurrentHashMap<>();
    {
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 30, 10, 0), "Завтрак", 500));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 30, 13, 0), "Обед", 1000));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 30, 20, 0), "Ужин", 500));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 31, 0, 0), "Еда на граничное значение", 100));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 31, 10, 0), "Завтрак", 1000));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 31, 13, 0), "Обед", 500));
        meals.put(count, new Meal(count++, LocalDateTime.of(2020, Month.JANUARY, 31, 20, 0), "Ужин", 410));
    }

    @Override
    public void create(Meal meal) {
        meal.setId(count++);
        meals.put(meal.getId(), meal);
    }

    @Override
    public Meal read(Integer id) {
        return meals.get(id);
    }

    @Override
    public void update(Meal meal) {
        if (meals.containsKey(meal.getId())){
            meals.replace(meal.getId(), meal);
        }
        else {
            log.debug("Не найдено блюдо с таким ID");
            throw new IllegalArgumentException("Не найдено блюдо с таким ID");
        }
    }

    @Override
    public List<Meal> getAll() {
        return new ArrayList<>(meals.values());
    }

    @Override
    public void delete(Integer id) {
        if (meals.containsKey(id)) {
            meals.remove(id);
        } else {
            log.debug("Не найдено блюдо с таким ID");
            throw new IllegalArgumentException("Не найдено блюдо с таким ID");
        }
    }

}
