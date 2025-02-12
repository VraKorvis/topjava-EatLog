package ru.javawebinar.topjava.web;

import org.slf4j.Logger;
import ru.javawebinar.topjava.DAO.MealDaoInMemory;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.model.MealTo;
import ru.javawebinar.topjava.util.MealsUtil;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import static org.slf4j.LoggerFactory.getLogger;

public class MealServlet extends HttpServlet {
    private static final Logger log = getLogger(MealServlet.class);

    private static final int CALORIES_PER_DAY = 2000;

    private static final String INSERT_OR_EDIT = "/meal.jsp";
    private static final String MEALS_LIST = "/meals.jsp";

    private static final String MEALS = "meals";

    private static final String DELETE = "delete";
    private static final String INSERT = "insert";
    private final MealDaoInMemory daoInMemory;

    public MealServlet() {
        daoInMemory = new MealDaoInMemory();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String forward = "";
        String action = request.getParameter("action");

        if (action == null) {
            log.debug("forward to meals list");
            forward = MEALS_LIST;
            request.setAttribute(MEALS, getAllMeals());
        }
        else {
            if (action.equalsIgnoreCase("edit")) {
                log.debug("forward to insert meal");
                forward = INSERT_OR_EDIT;
                int id = Integer.parseInt(request.getParameter("id"));
                request.setAttribute("meal", daoInMemory.read(id));
            } else if (action.equalsIgnoreCase(DELETE)) {
                log.debug("forward to delete meal");
                int id = Integer.parseInt(request.getParameter("id"));
                daoInMemory.delete(id);
                response.sendRedirect("meals");
                return;
            } else {
                log.debug("forward to insert meals");
                forward = INSERT_OR_EDIT;
            }
        }

        request.getRequestDispatcher(forward).forward(request, response);
    }

    private List<MealTo> getAllMeals() {
        return MealsUtil.filteredByStreams(daoInMemory.getAll(), LocalTime.of(0, 0), LocalTime.of(23, 59), CALORIES_PER_DAY);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        log.debug("redirect to edit meal");
        request.setCharacterEncoding("UTF-8");
        int calories = Integer.parseInt(request.getParameter("calories"));
        //TODO case when user do not choose date in input
        LocalDateTime ldt = LocalDateTime.parse(request.getParameter("date"), DateTimeFormatter.ISO_LOCAL_DATE_TIME);
        String description = request.getParameter("description");

        String id = request.getParameter("id");
        if (id == null || id.isEmpty()) {
            daoInMemory.create(new Meal(ldt, description, calories ));
        } else {
            int mealId = Integer.parseInt(id);
            daoInMemory.update(new Meal(mealId, ldt, description, calories ));
        }
        response.sendRedirect("meals");
 //        request.setAttribute(MEALS, getAllMeals());
//        request.getRequestDispatcher(MEALS_LIST).forward(request, response);
    }

}
