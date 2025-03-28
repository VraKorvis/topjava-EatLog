package ru.javawebinar.topjava.web.meal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.javawebinar.topjava.model.Meal;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import static ru.javawebinar.topjava.util.DateTimeUtil.parseLocalDate;
import static ru.javawebinar.topjava.util.DateTimeUtil.parseLocalTime;

@Controller
public class JspMealController {
    private static final Logger log = LoggerFactory.getLogger(JspMealController.class);

    private final MealRestController mealController;

    public JspMealController(MealRestController mealController) {
        this.mealController = mealController;
    }

    @PostMapping("/meals")
    public String setMeal(@ModelAttribute("meal") Meal meal, BindingResult result, Model model, @RequestParam(required = false) String id) {

        if (result.hasErrors()) {
            log.info(result.getAllErrors().toString());
            return "mealForm";
        }

        if (StringUtils.hasLength(id)) {
            mealController.update(meal, Integer.parseInt(id));
        } else {
            mealController.create(meal);
        }
        return "redirect:/meals";
    }

    @GetMapping("/meals")
    protected String getMeals(@RequestParam(value = "action", required = false) String action, HttpServletRequest request, Model model) {
        log.info("get meals: {}", action);
        switch (action == null ? "all" : action) {
            case "delete" -> {
                int id = getId(request);
                mealController.delete(id);
                return "redirect:/meals";
            }
            case "create", "update" -> {
                final Meal meal = "create".equals(action) ?
                        new Meal(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES), "", 1000) :
                        mealController.get(getId(request));
                model.addAttribute("meal", meal);
                return "mealForm";
            }
            case "filter" -> {
                LocalDate startDate = parseLocalDate(request.getParameter("startDate"));
                LocalDate endDate = parseLocalDate(request.getParameter("endDate"));
                LocalTime startTime = parseLocalTime(request.getParameter("startTime"));
                LocalTime endTime = parseLocalTime(request.getParameter("endTime"));
                model.addAttribute("meal", mealController.getBetween(startDate, startTime, endDate, endTime));
                return "meals";
            }
            default -> {
                model.addAttribute("meals", mealController.getAll());
                return "meals";
            }
        }
    }

    private int getId(HttpServletRequest request) {
        String paramId = Objects.requireNonNull(request.getParameter("id"));
        return Integer.parseInt(paramId);
    }
}
