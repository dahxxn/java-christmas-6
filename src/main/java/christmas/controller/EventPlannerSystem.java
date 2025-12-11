package christmas.controller;

import christmas.constant.DecemberCalendar;
import christmas.domain.Date;
import christmas.domain.Food;
import christmas.domain.MenuList;
import christmas.event.DdayEvent;
import christmas.event.GiftEvent;
import christmas.event.SpecialEvent;
import christmas.util.CostPrintFormat;
import christmas.view.InputView;
import christmas.view.OutputView;

public class EventPlannerSystem {
    Date date;
    MenuList menuList;
    int totalEventCost;
    boolean flag;

    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
        date = new Date(InputView.readDate());
        menuList = InputView.readMenu();
        totalEventCost = 0;
        flag = false;

        OutputView.printEventMessage(date.getDate());
        OutputView.printMenu(menuList.getMenuInfoToPrint());
        int totalPriceBeforeEvent = menuList.calculateTotalPrice();
        OutputView.printTotalPriceBeforeEvent(totalPriceBeforeEvent);

        String gift = checkGiftEvent(totalPriceBeforeEvent);
        String dday = checkDdayEvent(date.getDate());
        String normal = checkNormalEvent(date.getDate());
        String weekend = checkWeekendEvent(date.getDate());
        String special = checkSpecialEvent(date.getDate());

        OutputView.printEventLog(dday, normal, weekend, special, gift);

        OutputView.printTotalEventPrice(totalEventCost);
        if (flag) {
            totalEventCost -= Food.CHAMPAGNE.getPrice();
        }
        int cost = totalPriceBeforeEvent - totalEventCost;
        OutputView.printAfterEvent(cost);

        OutputView.print("<12월 이벤트 배지>");
        OutputView.print(checkBadge(cost));
    }

    private String checkGiftEvent(int totalPriceBeforeEvent) {
        String printEventMessage = "없음";
        String gift = null;
        if (GiftEvent.checkAvailable(totalPriceBeforeEvent)) {
            totalEventCost += Food.CHAMPAGNE.getPrice();
            printEventMessage = Food.CHAMPAGNE.getName() + " 1개";
            gift = "증정 이벤트: -" + CostPrintFormat.toCostFormat(Food.CHAMPAGNE.getPrice());
            flag = true;
        }
        OutputView.printGiftEvent(printEventMessage);

        return gift;
    }

    private String checkDdayEvent(int date) {
        String dday = null;
        int ddayEventCost = DdayEvent.getDdayEventCost(date);
        if (ddayEventCost > 0) {
            totalEventCost += ddayEventCost;
            dday = "크리스마스 디데이 할인: -" + CostPrintFormat.toCostFormat(ddayEventCost);
        }
        return dday;
    }

    private String checkNormalEvent(int date) {
        if (!menuList.checkDessertContains()) {
            return null;
        }

        int normalCost = menuList.getNormalEvent();
        totalEventCost += normalCost;
        return "평일 할인: -" + CostPrintFormat.toCostFormat(normalCost);
    }

    private String checkSpecialEvent(int date) {
        if (SpecialEvent.checkAvailable(date)) {
            totalEventCost += 1000;
            return "특별 할인: -" + CostPrintFormat.toCostFormat(1000);
        }
        return null;
    }

    private String checkWeekendEvent(int date) {
        if (DecemberCalendar.isWeekend(date)) {
            int weekendCost = menuList.getWeekendEvent();
            totalEventCost += weekendCost;
            return "주말 할인: -" + CostPrintFormat.toCostFormat(weekendCost);
        }
        return null;
    }

    private String checkBadge(int price) {
        if (price >= 20000) {
            return "산타";
        }
        if (price >= 10000) {
            return "트리";
        }
        if (price >= 5000) {
            return "별";
        }
        return "없음";
    }
}
