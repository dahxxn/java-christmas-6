package christmas;

import christmas.controller.EventPlannerSystem;

public class Application {
    public static void main(String[] args) {
        EventPlannerSystem eventPlannerSystem = new EventPlannerSystem();
        eventPlannerSystem.start();
    }
}
