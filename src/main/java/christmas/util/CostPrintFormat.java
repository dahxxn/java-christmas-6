package christmas.util;

public class CostPrintFormat {
    public static String toCostFormat(int price) {
        return String.format("%,d", price) + "원";
    }
}
