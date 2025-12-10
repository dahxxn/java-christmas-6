package christmas.constant;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Constant {
    public static final int START_OF_DATE = 1;
    public static final int END_OF_DATE = 31;
    public static final int MAX_FOOD_COUNT = 20;

    private static final Set<Integer> WEEKEND;
    private static final Set<Integer> SPECIAL;

    static {
        Set<Integer> weekend = new HashSet<>();
        Set<Integer> special = new HashSet<>();

        for (int i = 1; i <= END_OF_DATE; i += 7) {
            weekend.add(i);
        }
        for (int i = 2; i <= END_OF_DATE; i += 7) {
            weekend.add(i);
        }
        for (int i = 3; i <= END_OF_DATE; i += 7) {
            special.add(i);
        }
        special.add(25);

        WEEKEND = Collections.unmodifiableSet(weekend);
        SPECIAL = Collections.unmodifiableSet(special);
    }

    public static boolean isWeekend(int date) {
        return WEEKEND.contains(date);
    }

    public static boolean isSpecialDay(int date) {
        return SPECIAL.contains(date);
    }
}
