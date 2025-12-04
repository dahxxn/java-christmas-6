package christmas.constant;

import java.util.HashSet;
import java.util.Set;

public class Constant {
    public static final int START_OF_DATE = 1;
    public static final int END_OF_DATE = 31;
    public static final int MAX_FOOD_COUNT = 20;

    public static Set<Integer> WEEKEND;
    public static Set<Integer> SPECIAL;

    public Constant() {
        WEEKEND = new HashSet<>();
        SPECIAL = new HashSet<>();

        for (int i = 1; i <= END_OF_DATE; i += 7) {
            WEEKEND.add(i);
        }
        for (int i = 2; i <= END_OF_DATE; i += 7) {
            WEEKEND.add(i);
        }
        for (int i = 3; i <= END_OF_DATE; i += 7) {
            SPECIAL.add(i);
        }
        SPECIAL.add(25);
    }


}
