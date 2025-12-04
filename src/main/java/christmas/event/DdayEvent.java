package christmas.event;

import christmas.util.Validator;

public class DdayEvent {
    private static final int START_DATE = 1;
    private static final int END_DATE = 25;
    private static final int EVENT_COST = 100;

    public static int getDdayEventCost(int date) {
        if (Validator.range(date, START_DATE, END_DATE)) {
            return (date - 1) * EVENT_COST + 1000;
        }
        return 0;
    }
}
