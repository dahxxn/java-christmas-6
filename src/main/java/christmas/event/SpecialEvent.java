package christmas.event;

import static christmas.constant.Constant.SPECIAL;

public class SpecialEvent {
    private static final int START_DATE = 1;
    private static final int END_DATE = 31;

    public static boolean checkAvailable(int date) {
        if (SPECIAL.contains(date)) {
            return true;
        }
        return false;
    }
}
