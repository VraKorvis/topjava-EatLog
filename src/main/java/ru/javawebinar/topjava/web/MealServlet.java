package ru.javawebinar.topjava.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.model.Role;
import ru.javawebinar.topjava.model.User;
import ru.javawebinar.topjava.repository.MealRepository;
import ru.javawebinar.topjava.repository.inmemory.InMemoryMealRepository;
import ru.javawebinar.topjava.to.MealTo;
import ru.javawebinar.topjava.util.DateTimeUtil;
import ru.javawebinar.topjava.util.MealsUtil;
import ru.javawebinar.topjava.web.meal.AbstractRestController;
import ru.javawebinar.topjava.web.user.AdminRestController;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

public class MealServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(MealServlet.class);

//    private MealRepository repository;
    private AbstractRestController mealRestController;

    @Override
    public void init() {

//        repository = new InMemoryMealRepository();
        try (ConfigurableApplicationContext appCtx = new ClassPathXmlApplicationContext("spring/spring-app.xml")) {
            System.out.println("Bean definition names: " + Arrays.toString(appCtx.getBeanDefinitionNames()));
            mealRestController = appCtx.getBean(AbstractRestController.class);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        String id = request.getParameter("id");
        if (id != null) {
            Meal meal = new Meal(id.isEmpty() ? null : Integer.valueOf(id),
                    LocalDateTime.parse(request.getParameter("dateTime")),
                    request.getParameter("description"),
                    Integer.parseInt(request.getParameter("calories")));

            log.info(meal.isNew() ? "Create {}" : "Update {}", meal);
//        repository.save(SecurityUtil.authUserId(), meal);
            mealRestController.update(meal);
        }
        response.sendRedirect("meals");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        switch (action == null ? "all" : action) {
            case "delete":
                int id = getId(request);
                log.info("Delete id={}", id);
//                repository.delete(SecurityUtil.authUserId(), id);
                mealRestController.delete(id);
                response.sendRedirect("meals");
                break;
            case "create":
            case "update":
                final Meal meal = "create".equals(action) ?
                        new Meal(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES), "", 1000) :
                        mealRestController.get(getId(request));
//                        repository.get(SecurityUtil.authUserId(), getId(request));

                request.setAttribute("meal", meal);
                request.getRequestDispatcher("/mealForm.jsp").forward(request, response);
                break;
            case "all":
            default:
                log.info("getAll");
                request.setAttribute("meals",
                        getAll(request));
//                      MealsUtil.getTos(repository.getAll(SecurityUtil.authUserId()), MealsUtil.DEFAULT_CALORIES_PER_DAY));
                      request.getRequestDispatcher("/meals.jsp").forward(request, response);
                break;
        }
    }

    private int getId(HttpServletRequest request) {
        String paramId = Objects.requireNonNull(request.getParameter("id"));
        return Integer.parseInt(paramId);
    }

    private List<MealTo> getAll(HttpServletRequest request) {
        String dateFilter1 = request.getParameter("dateFilter1");
        String dateFilter2 = request.getParameter("dateFilter2");
        String timeFilter1 = request.getParameter("timeFilter1");
        String timeFilter2 = request.getParameter("timeFilter2");
        if (dateFilter1 == null && dateFilter2 == null || timeFilter1 == null && timeFilter2 == null) {
            return MealsUtil.getTos(mealRestController.getAll(), MealsUtil.DEFAULT_CALORIES_PER_DAY);
        } else {
            LocalDate startDate = LocalDate.MIN;
            LocalDate endDate = LocalDate.MAX;
            LocalTime startTime = LocalTime.MIN;
            LocalTime endTime = LocalTime.MAX;
            if (dateFilter1 != null && !Objects.requireNonNull(dateFilter1).isEmpty()) {
                startDate = LocalDate.parse(dateFilter1);
            }
            if (dateFilter2 != null && !Objects.requireNonNull(dateFilter2).isEmpty()) {
                endDate = LocalDate.parse(dateFilter2);
            }
            if (timeFilter1 != null && !Objects.requireNonNull(timeFilter1).isEmpty()) {
                startTime = LocalTime.parse(timeFilter1);
            }
            if (timeFilter2 != null && !Objects.requireNonNull(timeFilter2).isEmpty()) {
                endTime = LocalTime.parse(timeFilter2);
            }

            return MealsUtil.getFilteredTos(mealRestController.getAll(), MealsUtil.DEFAULT_CALORIES_PER_DAY,
                    startDate, endDate, startTime, endTime);
        }


    }
}
