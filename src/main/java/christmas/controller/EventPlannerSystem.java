package christmas.controller;

import christmas.constant.Constant;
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

    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
        date = new Date(InputView.readDate());
        menuList = InputView.readMenu();
        totalEventCost = 0;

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
        OutputView.printAfterEvent(totalPriceBeforeEvent - totalEventCost);
    }

    private String checkGiftEvent(int totalPriceBeforeEvent) {
        String printEventMessage = "없음";
        String gift = null;
        if (GiftEvent.checkAvailable(totalPriceBeforeEvent)) {
            printEventMessage = Food.CHAMPAGNE.getName() + " 1개";
            gift = "증정 이벤트: -" + CostPrintFormat.toCostFormat(Food.CHAMPAGNE.getPrice());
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
        if (new Constant().WEEKEND.contains(date)) {
            int weekendCost = menuList.getWeekendEvent();
            totalEventCost += weekendCost;
            return "주말 할인: -" + CostPrintFormat.toCostFormat(weekendCost);
        }
        return null;
    }
}
