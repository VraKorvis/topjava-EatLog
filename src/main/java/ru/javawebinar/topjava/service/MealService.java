package ru.javawebinar.topjava.service;

import org.springframework.stereotype.Service;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.repository.MealRepository;

import java.util.List;
import java.util.stream.Collectors;

import static ru.javawebinar.topjava.util.ValidationUtil.checkNotFound;

@Service
public class MealService {

    private final MealRepository repository;   

    public MealService(MealRepository repository) {
        this.repository = repository;
    }

    public Meal create(Integer userId, Meal meal) {
        return repository.save(userId, meal);
    }

    public void delete(Integer userId, int id) {
        checkNotFound(repository.delete(userId, id), id);
    }

    public Meal get(Integer userId, int id) {
        return checkNotFound(repository.get(userId, id), id);
    }

    public List<Meal> getAll(Integer userId) {
        return repository.getAll(userId).stream()
                .sorted((m1, m2) -> m2.getDate().compareTo(m1.getDate())).collect(Collectors.toList());
    }

    public void update(Integer userId, Meal meal) {
        checkNotFound(repository.save(userId, meal), meal.getId());
    }

}