package christmas.event;

import christmas.constant.Constant;

public class SpecialEvent {
    private static final int START_DATE = 1;
    private static final int END_DATE = 31;

    public static boolean checkAvailable(int date) {
        return Constant.isSpecialDay(date);
    }
}
