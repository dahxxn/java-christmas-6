package christmas.constant;

public class DecemberCalendar {
    public static final int START_DATE = 1;
    public static final int END_DATE = 31;
    public static final int CHRISTMAS = 25;

    private static final int DECEMBER_FIRST_DAY = 5;

    public static boolean isWeekend(int date) {
        int dayOfWeek = (DECEMBER_FIRST_DAY + date - 1) % 7;
        return dayOfWeek == 5 || dayOfWeek == 6;
    }

    public static boolean isSpecialDay(int date) {
        int dayOfWeek = (DECEMBER_FIRST_DAY + date - 1) % 7;
        return dayOfWeek == 0 || date == CHRISTMAS;
    }

    public static boolean isWeekday(int date) {
        return !isWeekend(date);
    }
}
