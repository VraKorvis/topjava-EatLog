package ru.javawebinar.topjava.web;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.ModelAndView;
import ru.javawebinar.topjava.AuthorizedUser;
import ru.javawebinar.topjava.to.UserTo;
import ru.javawebinar.topjava.util.ValidationUtil;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Autowired
    private final MessageSourceAccessor messageSourceAccessor;

    private static final String EXCEPTION_DUPLICATE_EMAIL = "exception.duplicateEmail";
    private static final String EXCEPTION_DUPLICATE_DATETIME = "Meal with this datetime already exists";

    private static Map<String, String> CONSTRAINS_I18N_MAP = Map.of(
            "users_unique_email_idx", EXCEPTION_DUPLICATE_EMAIL,
            "meal_unique_user_datetime_idx", EXCEPTION_DUPLICATE_DATETIME);

    public GlobalExceptionHandler(MessageSourceAccessor messageSourceAccessor) {
        this.messageSourceAccessor = messageSourceAccessor;
    }

    @ExceptionHandler(Exception.class)
    public ModelAndView defaultErrorHandler(HttpServletRequest req, Exception e) throws Exception {
        log.error("Exception at request " + req.getRequestURL(), e);
        Throwable rootCause = ValidationUtil.getRootCause(e);

        HttpStatus httpStatus = HttpStatus.INTERNAL_SERVER_ERROR;
        ModelAndView mav = new ModelAndView("exception",
                Map.of("exception", rootCause, "message", rootCause.toString(), "status", httpStatus));
        mav.setStatus(httpStatus);

        // Interceptor is not invoked, put userTo
        AuthorizedUser authorizedUser = SecurityUtil.safeGet();
        if (authorizedUser != null) {
            mav.addObject("userTo", authorizedUser.getUserTo());
        }
        return mav;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ModelAndView handleDuplicateEmail(HttpServletRequest req, DataIntegrityViolationException e) {
        log.error("Exception at request " + req.getRequestURL(), e);

        Throwable rootCause = ValidationUtil.getRootCause(e);
        String rootMsg = rootCause.getMessage();

        ModelAndView mav = new ModelAndView("profile");
        mav.setStatus(HttpStatus.CONFLICT);

        UserTo userTo = new UserTo();
        mav.addObject("userTo", new UserTo());
        mav.addObject("register", true);
        if (rootMsg != null) {
            String lowerCaseMsg = rootMsg.toLowerCase();
            for (Map.Entry<String, String> entry : CONSTRAINS_I18N_MAP.entrySet()) {
                if (lowerCaseMsg.contains(entry.getKey())) {
                    String localizedMessage = messageSourceAccessor.getMessage("exception.duplicateEmail", new Object[]{}, LocaleContextHolder.getLocale());

                    mav.addObject("org.springframework.validation.BindingResult.userTo", createBindingResult(userTo, localizedMessage));
                    return mav;
                }
            }
        }

        mav.addObject("error", "Data error occurred");
        mav.addObject("userTo", new UserTo());
        mav.addObject("register", true);
        return mav;
    }

    private BindingResult createBindingResult(UserTo userTo, String localizedMessage) {
        DataBinder binder = new DataBinder(userTo);
        binder.getBindingResult().rejectValue("email", "error.userTo", localizedMessage);
        return binder.getBindingResult();
    }


}
