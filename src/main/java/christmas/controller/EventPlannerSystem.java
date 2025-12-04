package christmas.controller;

import christmas.view.OutputView;

public class EventPlannerSystem {
    public void start() {
        process();
    }

    private void process() {
        OutputView.printOpeningMessage();
    }
}
