package christmas.view;


public class OutputView {

    private static final String OPENING_MESSAGE = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";
    private static final String MENU_HEADER = "<주문 메뉴>";

    public static void print(String message) {
        System.out.println(message);
    }

    public static void println() {
        System.out.println();
    }

    public static void printMenu(String menuInfo) {
        println();
        print(MENU_HEADER);
        print(menuInfo);
    }

    public static void printOpeningMessage() {
        print(OPENING_MESSAGE);
    }
}