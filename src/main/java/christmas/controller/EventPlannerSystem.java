package christmas.controller;

import christmas.constant.Constant;
import christmas.domain.Date;
import christmas.domain.Food;
import christmas.domain.MenuList;
import christmas.event.DdayEvent;
import christmas.event.GiftEvent;
import christmas.event.NormalEvent;
import christmas.event.SpecialEvent;
import christmas.util.CostPrintFormat;
import christmas.view.InputView;
import christmas.view.OutputView;

public class EventPlannerSystem {
    private Date date;
    private MenuList menuList;
    private int totalBenefit;
    private int giftBenefit;

    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
        collectDateAndMenu();
        initializeBenefit();

        int totalPriceBeforeEvent = menuList.calculateTotalPrice();
        printOrderInformation(totalPriceBeforeEvent);

        EventLog eventLog = evaluateEvents(totalPriceBeforeEvent);
        printEventResult(totalPriceBeforeEvent, eventLog);
    }

    private void collectDateAndMenu() {
        date = new Date(InputView.readDate());
        menuList = InputView.readMenu();
    }

    private void initializeBenefit() {
        totalBenefit = 0;
        giftBenefit = 0;
    }

    private void printOrderInformation(int totalPriceBeforeEvent) {
        OutputView.printEventMessage(date.getDate());
        OutputView.printMenu(menuList.getMenuInfoToPrint());
        OutputView.printTotalPriceBeforeEvent(totalPriceBeforeEvent);
    }

    private EventLog evaluateEvents(int totalPriceBeforeEvent) {
        String gift = checkGiftEvent(totalPriceBeforeEvent);
        String dday = checkDdayEvent(date.getDate());
        String normal = checkNormalEvent(date.getDate());
        String weekend = checkWeekendEvent(date.getDate());
        String special = checkSpecialEvent(date.getDate());
        return new EventLog(dday, normal, weekend, special, gift);
    }

    private void printEventResult(int totalPriceBeforeEvent, EventLog eventLog) {
        OutputView.printEventLog(eventLog.dday(), eventLog.normal(), eventLog.weekend(), eventLog.special(), eventLog.gift());
        OutputView.printTotalEventPrice(totalBenefit);
        int totalDiscount = totalBenefit - giftBenefit;
        int cost = totalPriceBeforeEvent - totalDiscount;
        OutputView.printAfterEvent(cost);
        OutputView.print("<12월 이벤트 배지>");
        OutputView.print(checkBadge(totalBenefit));
    }

    private String checkGiftEvent(int totalPriceBeforeEvent) {
        String printEventMessage = "없음";
        String gift = null;
        if (GiftEvent.checkAvailable(totalPriceBeforeEvent)) {
            giftBenefit = Food.CHAMPAGNE.getPrice();
            totalBenefit += giftBenefit;
            printEventMessage = Food.CHAMPAGNE.getName() + " 1개";
            gift = "증정 이벤트: -" + CostPrintFormat.toCostFormat(giftBenefit);
        }
        OutputView.printGiftEvent(printEventMessage);

        return gift;
    }

    private String checkDdayEvent(int date) {
        String dday = null;
        int ddayEventCost = DdayEvent.getDdayEventCost(date);
        if (ddayEventCost > 0) {
            totalBenefit += ddayEventCost;
            dday = "크리스마스 디데이 할인: -" + CostPrintFormat.toCostFormat(ddayEventCost);
        }
        return dday;
    }

    private String checkNormalEvent(int date) {
        if (!NormalEvent.checkAvailable(date)) {
            return null;
        }
        if (!menuList.checkDessertContains()) {
            return null;
        }

        int normalCost = menuList.getNormalEvent();
        totalBenefit += normalCost;
        return "평일 할인: -" + CostPrintFormat.toCostFormat(normalCost);
    }

    private String checkSpecialEvent(int date) {
        if (SpecialEvent.checkAvailable(date)) {
            totalBenefit += 1000;
            return "특별 할인: -" + CostPrintFormat.toCostFormat(1000);
        }
        return null;
    }

    private String checkWeekendEvent(int date) {
        if (!Constant.isWeekend(date)) {
            return null;
        }
        int weekendCost = menuList.getWeekendEvent();
        if (weekendCost == 0) {
            return null;
        }
        totalBenefit += weekendCost;
        return "주말 할인: -" + CostPrintFormat.toCostFormat(weekendCost);
    }

    private String checkBadge(int benefit) {
        if (benefit >= 20000) {
            return "산타";
        }
        if (benefit >= 10000) {
            return "트리";
        }
        if (benefit >= 5000) {
            return "별";
        }
        return "없음";
    }

    private static class EventLog {
        private final String dday;
        private final String normal;
        private final String weekend;
        private final String special;
        private final String gift;

        private EventLog(String dday, String normal, String weekend, String special, String gift) {
            this.dday = dday;
            this.normal = normal;
            this.weekend = weekend;
            this.special = special;
            this.gift = gift;
        }

        private String dday() {
            return dday;
        }

        private String normal() {
            return normal;
        }

        private String weekend() {
            return weekend;
        }

        private String special() {
            return special;
        }

        private String gift() {
            return gift;
        }
    }
}
