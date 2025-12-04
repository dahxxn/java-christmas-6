package christmas.domain;

import java.util.ArrayList;
import java.util.List;

public class MenuList {
    private List<Menu> menuList;
    private boolean avaliable;

    public MenuList() {
        this.menuList = new ArrayList<>();
        this.avaliable = false;
    }

    public void addMenu(Menu menu) {
        if (!avaliable && !menu.getMenu().getCategory().equals(FoodCategory.DRINK)) {
            avaliable = true;
        }
        this.menuList.add(menu);
    }

    public boolean isExist(Food newFood) {
        for (Menu menu : menuList) {
            if (menu.getMenu() == newFood) {
                return true;
            }
        }
        return false;
    }

    public boolean isAvaliable() {
        return this.avaliable;
    }

    public String getMenuInfoToPrint() {
        StringBuilder sb = new StringBuilder();
        for (Menu menu : menuList) {
            sb.append(menu.getMenuInfoToPrint());
            sb.append("\n");
        }
        return sb.toString();
    }

    public int calculateTotalPrice() {
        int totalPrice = 0;
        for (Menu menu : menuList) {
            totalPrice += (menu.getMenu().getPrice() * menu.getCount());
        }
        return totalPrice;
    }

    public boolean checkDessertContains() {
        for (Menu menu : menuList) {
            if (menu.getMenu().getCategory().equals(FoodCategory.DESSERT)) {
                return true;
            }
        }
        return false;
    }

    public int getNormalEvent() {
        int normalPrice = 0;
        for (Menu menu : menuList) {
            if (menu.getMenu().getCategory().equals(FoodCategory.DESSERT)) {
                normalPrice += (2023 * menu.getCount());
            }
        }
        return normalPrice;
    }

    public int getWeekendEvent() {
        int weekendPrice = 0;
        for (Menu menu : menuList) {
            if (menu.getMenu().getCategory().equals(FoodCategory.MAIN)) {
                weekendPrice += (2023 * menu.getCount());
            }
        }
        return weekendPrice;
    }
}
