package ru.javawebinar.topjava.util.datetimeutil.api;

public class RegexConst {
    public static final String LOCAL_TIME = "^\\d{2}:\\d{2}(:\\d{2}(\\.\\d+)?)?$";
    public static final String LOCAL_DATE = "\\d{4}-\\d{2}-\\d{2}";
    public static final String LOCAL_DATE_TIME = "\\d{4}-\\d{2}-\\d{2}T\\d{2}:\\d{2}(:\\d{2})?";

    private RegexConst() {}
}
