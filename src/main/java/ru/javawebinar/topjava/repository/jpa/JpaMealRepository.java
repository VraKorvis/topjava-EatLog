package ru.javawebinar.topjava.repository.jpa;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.model.User;
import ru.javawebinar.topjava.repository.MealRepository;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import java.time.LocalDateTime;
import java.util.List;

@Repository
@Transactional(readOnly = true)
public class JpaMealRepository implements MealRepository {

    /*
    @Autowired
    private SessionFactory sessionFactory;

    private Session openSession() {
        return sessionFactory.getCurrentSession();
    }
*/

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public Meal save(Meal meal, int userId) {
        User ref = em.getReference(User.class, userId);
        meal.setUser(ref);
        if (meal.isNew()){
            em.persist(meal);
        }
        else {
           // variant 1
//            int affected = em.createNamedQuery(Meal.UPDATE)
//                    .setParameter( 1, meal.getDescription())
//                    .setParameter( 2, meal.getCalories())
//                    .setParameter( 3, meal.getDateTime())
//                    .setParameter( 4, meal.id())
//                    .setParameter( 5, userId).executeUpdate();
//            if (affected == 0){
//                return null;
//            }
            //TODO test efficiency measure code execution
            //variant 2
//            Meal existingMeal = em.find(Meal.class, meal.getId());
//            if (existingMeal != null && existingMeal.getUser().id() == userId) {
//                existingMeal.setDescription(meal.getDescription());
//                existingMeal.setCalories(meal.getCalories());
//                existingMeal.setDateTime(meal.getDateTime());
//                return em.merge(existingMeal);
//            }
//            return null;

            //variant 3
            if (get(meal.getId(), userId) == null) {
                return null;
            }
            em.merge(meal);
        }
        return meal;
    }

    @Transactional
    @Override
    public boolean delete(int id, int userId) {
        return em.createNamedQuery(Meal.DELETE)
                .setParameter(1, id)
                .setParameter(2, userId)
                .executeUpdate() != 0;
    }

    @Override
    public Meal get(int id, int userId) {
        try {
            return em.createNamedQuery(Meal.BY_ID, Meal.class)
                    .setParameter(1, id)
                    .setParameter(2, userId)
                    .getSingleResult();
        }
        catch (NoResultException e){
            return null;
        }
    }

    @Override
    public List<Meal> getAll(int userId) {
        return em.createNamedQuery(Meal.ALL_SORTED, Meal.class)
                .setParameter(1, userId)
                .getResultList();
    }

    @Override
    public List<Meal> getBetweenHalfOpen(LocalDateTime startDateTime, LocalDateTime endDateTime, int userId) {
        return em.createNamedQuery(Meal.ALL_SORTED_FILTERED, Meal.class)
                .setParameter(1, startDateTime)
                .setParameter(2, endDateTime)
                .setParameter(3, userId)
                .getResultList();
    }
}