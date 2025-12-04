package christmas.controller;

import christmas.domain.Date;
import christmas.domain.MenuList;
import christmas.view.InputView;
import christmas.view.OutputView;

public class EventPlannerSystem {
    Date date;
    MenuList menuList;

    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
        date = new Date(InputView.readDate());
        menuList = InputView.readMenu();

        OutputView.printEventMessage(date.getDate());
        OutputView.printMenu(menuList.getMenuInfoToPrint());
        OutputView.printTotalPriceBeforeEvent(menuList.calculateTotalPrice());
    }
}
