package christmas.controller;

import christmas.domain.Date;
import christmas.domain.Food;
import christmas.domain.MenuList;
import christmas.event.GiftEvent;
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

        checkGiftEvent(totalPriceBeforeEvent);
    }

    private void checkGiftEvent(int totalPriceBeforeEvent) {
        String printEventMessage = "없음";
        if (GiftEvent.checkAvailable(totalPriceBeforeEvent)) {
            totalEventCost += Food.CHAMPAGNE.getPrice();
            printEventMessage = Food.CHAMPAGNE.getName() + " 1개";
        }
        OutputView.printGiftEvent(printEventMessage);

    }
}
