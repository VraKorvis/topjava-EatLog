package ru.javawebinar.topjava.repository.inmemory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.repository.MealRepository;
import ru.javawebinar.topjava.util.DateTimeUtil;
import ru.javawebinar.topjava.util.MealsUtil;
import ru.javawebinar.topjava.web.MealServlet;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@Repository
public class InMemoryMealRepository implements MealRepository {
    private static final Logger log = LoggerFactory.getLogger(MealServlet.class);
    private final Map<Integer, Meal> mealsMap = new ConcurrentHashMap<>();
    private final Map<Integer, List<Integer>> userMealsMap = new ConcurrentHashMap<>(); //key userId List - meals id list
    private final AtomicInteger counter = new AtomicInteger(0);

    {
        MealsUtil.meals.forEach((Meal meal) -> save(1, meal));
        MealsUtil.meals2.forEach((Meal meal) -> save(2, meal));
    }

    @Override
    public Meal save(Integer userId, Meal meal) {
        log.debug("saving meal: {}", meal);
        if (meal.isNew()) {
            meal.setId(counter.incrementAndGet());
            mealsMap.put(meal.getId(), meal);
            userMealsMap.computeIfAbsent(userId, k -> new ArrayList<>()).add(meal.getId());
            return meal;
        }
        else if (isMealOwnedByUser(userId, meal.getId())) {
            // handle case: update, but not present in storage
            return mealsMap.computeIfPresent(meal.getId(), (id, oldMeal) -> meal);
        }
        return null;
    }

    @Override
    public boolean delete(Integer userId, int id) {
        log.debug("deleting meal: {}", id);
        if (isMealOwnedByUser(userId, id)) {
            List<Integer> mealsId = userMealsMap.get(id);
            mealsId.forEach((Integer mealId) -> {
                if (mealId.equals(id)) {
                    mealsMap.remove(mealId);
                }
            });
            return mealsMap.remove(id) != null;
        }
        return false;
    }

    @Override
    public Meal get(Integer userId, int id) {
        log.debug("getting meal: {}", id);
        return isMealOwnedByUser(userId, id) ? mealsMap.get(id) : null;
    }


    @Override
    public Collection<Meal> getAll(Integer userId) {
        log.debug("getting meals: {}", userId);
        return mealsMap.values().stream()
                .filter(meal -> isMealOwnedByUser(userId, meal.getId()))
                .collect(Collectors.toList());
    }

    private boolean isMealOwnedByUser(Integer userId, Integer mealId) {
        List<Integer> userMeals = userMealsMap.get(userId);
        return userMeals != null && userMeals.contains(mealId);
    }

}

