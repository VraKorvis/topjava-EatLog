package ru.javawebinar.topjava.web.meal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.javawebinar.topjava.model.Meal;
import ru.javawebinar.topjava.service.MealService;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

import static ru.javawebinar.topjava.util.DateTimeUtil.parseLocalDate;
import static ru.javawebinar.topjava.util.DateTimeUtil.parseLocalTime;

@Controller
public class JspMealController extends AbstractMealController {
    private final String mealsPath = "meals";
    private final String redirect_meals = "redirect:/meals";

    private static final Logger log = LoggerFactory.getLogger(JspMealController.class);

    public JspMealController(MealService service) {
        super(service);
    }

    @PostMapping("meals/edit/{id}")
    public String setMeal(@ModelAttribute("meal") Meal meal, BindingResult result, Model model, @RequestParam(required = false) String id) {

        if (result.hasErrors()) {
            log.info(result.getAllErrors().toString());
            return "mealForm";
        }

        if (StringUtils.hasLength(id)) {
            update(meal, Integer.parseInt(id));
        } else {
            create(meal);
        }
        return redirect_meals;
    }

    @GetMapping("meals/delete/{id}")
    public String deleteMeal(@PathVariable("id") int id) {
        log.info("get filter delete:");
        delete(id);
        return redirect_meals;
    }

    @GetMapping("/meals/edit/{id}")
    public String updateMeal(@PathVariable("id") int id, Model model) {
        log.info("get filter updateMeal:");
        model.addAttribute("meal", get(id));
        return "mealForm";
    }

    @GetMapping("/meals/create")
    public String createMeal(Model model) {
        log.info("get filter createMeal:");
        final Meal newMeal = new Meal(LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES), "", 1000);
        model.addAttribute("meal", newMeal);
        return "mealForm";
    }

    @GetMapping("/meals/filter")
    public String getFilterMeals(HttpServletRequest request, Model model) {
        log.info("get filter meals:");
        LocalDate startDate = parseLocalDate(request.getParameter("startDate"));
        LocalDate endDate = parseLocalDate(request.getParameter("endDate"));
        LocalTime startTime = parseLocalTime(request.getParameter("startTime"));
        LocalTime endTime = parseLocalTime(request.getParameter("endTime"));
        model.addAttribute("meal", getBetween(startDate, startTime, endDate, endTime));
        return "meals";
    }

    @GetMapping("/meals/all")
    protected String getMeals(Model model) {
        log.info("get meals:");
        model.addAttribute("meals", getAll());
        return "meals";
    }

    private int getId(HttpServletRequest request) {
        String paramId = Objects.requireNonNull(request.getParameter("id"));
        return Integer.parseInt(paramId);
    }
}
