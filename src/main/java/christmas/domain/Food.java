package christmas.domain;

import static christmas.domain.FoodCategory.APPETIZER;
import static christmas.domain.FoodCategory.DESSERT;
import static christmas.domain.FoodCategory.DRINK;
import static christmas.domain.FoodCategory.MAIN;

import christmas.exception.BusinessException;
import christmas.exception.ErrorCode;

public enum Food {
    MUSHROOM_SOUP(APPETIZER, "양송이수프", 6000),
    TEA_PAS(APPETIZER, "티파스", 5500),
    SALAD(APPETIZER, "시저샐러드", 8000),

    TEA_BORN_STEAK(MAIN, "티본스테이크", 55000),
    BBQ_LIP(MAIN, "바비큐립", 54000),
    SEAFOOD_PASTA(MAIN, "해산물파스타", 35000),
    CHRISTMAS_PASTA(MAIN, "크리스마스파스타", 25000),

    CHOCO_CAKE(DESSERT, "초코케이크", 15000),
    ICE_CREAM(DESSERT, "아이스크림", 5000),

    ZERO_COKE(DRINK, "제로콜라", 3000),
    RED_WINE(DRINK, "레드와인", 60000),
    CHAMPAGNE(DRINK, "샴페인", 25000);

    private FoodCategory category;
    private String name;
    private int price;

    Food(FoodCategory category, String name, int price) {
        this.category = category;
        this.name = name;
        this.price = price;
    }

    public static Food getFoodByName(String name) {

        for (Food food : Food.values()) {
            if (food.name.equals(name)) {
                return food;
            }
        }
        throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public FoodCategory getCategory() {
        return category;
    }
}
