package christmas.event;

import christmas.constant.DecemberCalendar;
import christmas.util.Validator;

public class NormalEvent {
    private static final int START_DATE = 1;
    private static final int END_DATE = 31;
    private static final int EVENT_COST = 2023;

    public static boolean checkAvailable(int date) {
        if (Validator.range(date, START_DATE, END_DATE) && DecemberCalendar.isWeekday(date)) {
            return true;
        }
        return false;
    }
}
