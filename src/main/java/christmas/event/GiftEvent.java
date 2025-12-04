package christmas.event;

public class GiftEvent {
    private static final int START_DATE = 1;
    private static final int END_DATE = 31;
    private static final int CONDITION_COST = 120000;

    public static boolean checkAvailable(int totalCost) {
        return totalCost >= CONDITION_COST;
    }

}
