package christmas.util;


public class Validator {

    public static boolean notEmpty(String value) {
        if (value == null || value.isBlank()) {
            return false;
        }
        return true;
    }

    public static boolean range(int number, int min, int max) {
        if (number < min || number > max) {
            return false;
        }
        return true;
    }
}