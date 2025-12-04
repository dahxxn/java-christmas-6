package christmas.domain;

public class Menu {
    private Food menu;
    private int count;

    public Menu(Food menu, int count) {
        this.menu = menu;
        this.count = count;
    }

    public Food getMenu() {
        return menu;
    }

    public String getMenuInfoToPrint() {
        return menu.getName() + " " + count + "개";
    }

    public void updateGift() {
        this.count++;
    }

    public int getCount() {
        return count;
    }

}
