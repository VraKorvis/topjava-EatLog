package ru.javawebinar.topjava.repository.datajpa;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import ru.javawebinar.topjava.model.Meal;

import java.time.LocalDateTime;
import java.util.List;

@Transactional(readOnly = true)
public interface CrudMealRepository extends JpaRepository<Meal, Integer> {
    @Transactional
    @Modifying
    // @Query(name = User.DELETE)
    @Query("DELETE FROM Meal m WHERE m.id=:id AND m.user.id=:userId")
    int delete(@Param("id") int id, @Param("userId") int userId);

    // @Query(name = Meal.ALL_SORTED)
    @Query("SELECT m FROM Meal m WHERE m.user.id=:userId ORDER BY m.dateTime DESC")
    List<Meal> getAll(@Param("userId") int userId);


    // @Query(name = Meal.ALL_SORTED)
//    @Query("SELECT m FROM Meal m LEFT JOIN FETCH m.user ORDER BY m.dateTime DESC")
    @EntityGraph(attributePaths = {"user"})
    @Query("SELECT m FROM Meal m ORDER BY m.dateTime DESC")
    List<Meal> getAllWithUser(@Param("userId") int userId);

    // @Query(name = Meal.GET_BETWEEN)
    @Query("SELECT m FROM Meal m WHERE m.user.id=:userId AND m.dateTime >= :startDateTime AND m.dateTime < :endDateTime ORDER BY m.dateTime DESC")
    List<Meal> getBetween(@Param("startDateTime") LocalDateTime startDateTime, @Param("endDateTime") LocalDateTime endDateTime, @Param("userId") int userId);

    //    @Query("SELECT m FROM Meal m LEFT JOIN FETCH m.user u WHERE u.id = :userId ORDER BY m.dateTime DESC")
    @EntityGraph(attributePaths = {"user"})
    @Query("SELECT m FROM Meal m WHERE m.user.id = :userId ORDER BY m.dateTime DESC")
    List<Meal> findMealsWithUser(@Param("userId") int userId);
}
