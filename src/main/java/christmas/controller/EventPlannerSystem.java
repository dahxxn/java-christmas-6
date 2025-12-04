package christmas.controller;

import christmas.domain.Date;
import christmas.view.InputView;
import christmas.view.OutputView;

public class EventPlannerSystem {
    Date date;

    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
        date = new Date(InputView.readDate());
    }
}
