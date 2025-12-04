package christmas.view;


public class OutputView {

    private static final String OPENING_MESSAGE = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";

    public static void print(String message) {
        System.out.println(message);
    }

    public static void println() {
        System.out.println();
    }

    public void printMenu() {
        System.out.println("<주문 메뉴>");
        // ...
    }

    public static void printOpeningMessage() {
        print(OPENING_MESSAGE);
    }
}