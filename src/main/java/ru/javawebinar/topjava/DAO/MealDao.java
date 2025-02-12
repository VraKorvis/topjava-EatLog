package ru.javawebinar.topjava.DAO;

import ru.javawebinar.topjava.model.Meal;

import java.util.List;

public interface MealDao {
    void create(Meal meal);
    Meal read(Integer id);
    void update(Meal meal);
    void delete(Integer id);
    List<Meal> getAll();
}
