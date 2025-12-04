package christmas.view;


import christmas.util.CostPrintFormat;

public class OutputView {

    private static final String OPENING_MESSAGE = "안녕하세요! 우테코 식당 12월 이벤트 플래너입니다.";
    private static final String EVENT_MESSAGE_FORMAT = "12월 %d일에 우테코 식당에서 받을 이벤트 혜택 미리 보기!";
    private static final String MENU_HEADER = "<주문 메뉴>";
    private static final String TOTAL_PRICE_HEADER = "<할인 전 총주문 금액>";
    private static final String GIFT_EVENT_HEADER = "<증정 메뉴>";
    private static final String EVENT_LOG_HEADER = "<혜택 내역>";
    private static final String TOTAL_EVENT_HEADER = "<총혜택 금액>";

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

    public static void printEventMessage(int date) {
        System.out.printf(EVENT_MESSAGE_FORMAT, date);
        println();
    }

    public static void printTotalPriceBeforeEvent(int totalPrice) {
        print(TOTAL_PRICE_HEADER);
        print(CostPrintFormat.toCostFormat(totalPrice));
    }

    public static void printGiftEvent(String giftInfo) {
        println();
        print(GIFT_EVENT_HEADER);
        print(giftInfo);
    }

    public static void printEventLog(String dday, String normal, String weekend, String special, String gift) {
        print(EVENT_LOG_HEADER);
        if (gift == null && dday == null && normal == null && weekend == null && special == null) {
            print("없음");
            return;
        }

        if (dday != null) {
            print(dday);
        }
        if (normal != null) {
            print(normal);
        }

        if (weekend != null) {
            print(weekend);
        }
        if (special != null) {
            print(special);
        }

        if (gift != null) {
            print(gift);
        }
    }

    public static void printTotalEventPrice(int cost) {
        print(TOTAL_EVENT_HEADER);
        if (cost == 0) {
            print("없음");
            return;
        }
        print("-" + CostPrintFormat.toCostFormat(cost));
    }

    public static void printAfterEvent(int cost) {
        print("<할인 후 예상 결제 금액>");
        print(CostPrintFormat.toCostFormat(cost));
    }


}