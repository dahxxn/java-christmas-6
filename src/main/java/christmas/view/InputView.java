package christmas.view;


import static christmas.constant.Constant.END_OF_DATE;
import static christmas.constant.Constant.MAX_FOOD_COUNT;
import static christmas.constant.Constant.START_OF_DATE;

import camp.nextstep.edu.missionutils.Console;
import christmas.domain.Food;
import christmas.domain.Menu;
import christmas.domain.MenuList;
import christmas.exception.BusinessException;
import christmas.exception.ErrorCode;
import christmas.exception.GlobalExceptionHandler;
import christmas.util.Parser;
import christmas.util.Validator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputView {
    private static final String INPUT_DATE_MESSAGE = "12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)";
    private static final String INPUT_MENU_MESSAGE = "주문하실 메뉴를 메뉴와 개수를 알려 주세요. (e.g. 해산물파스타-2,레드와인-1,초코케이크-1)";
    private static final String MENU_FORMAT_REGEX = "^(.+)-(\\d+)$";
    private static final Pattern MENU_PATTERN = Pattern.compile(MENU_FORMAT_REGEX);

    public static String readLine() {
        return Console.readLine().trim();
    }

    public static String read(String message) {
        OutputView.print(message);
        return readLine();
    }

    public static int readDate() {
        return GlobalExceptionHandler.inputUntilSuccess(() -> {
            String rawDate = read(INPUT_DATE_MESSAGE);
            if (!Validator.notEmpty(rawDate)) {
                throw new BusinessException(ErrorCode.INVALID_DATE_INPUT);
            }

            int date = getDate(rawDate);
            if (!Validator.range(date, START_OF_DATE, END_OF_DATE)) {
                throw new BusinessException(ErrorCode.INVALID_DATE_INPUT);
            }
            return date;
        });
    }

    public static MenuList readMenu() {
        return GlobalExceptionHandler.inputUntilSuccess(() -> {
            String rawMenuLine = read(INPUT_MENU_MESSAGE);
            if (!Validator.notEmpty(rawMenuLine)) {
                throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
            }
            MenuList menuList = generateMenuList(rawMenuLine);
            if (!menuList.isAvaliable()) {
                throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
            }
            return menuList;
        });
    }

    private static MenuList generateMenuList(String rawMenu) {
        String[] rawMenus = rawMenu.split(",");
        int totalMenuCount = 0;
        MenuList menuList = new MenuList();

        for (String menuInfo : rawMenus) {
            String trimmedMenuInfo = menuInfo.trim();

            Matcher matcher = MENU_PATTERN.matcher(trimmedMenuInfo);

            if (!matcher.matches()) {
                throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
            }

            String menuName = matcher.group(1);
            Food food = getFood(menuName, menuList);

            String rawCount = matcher.group(2);
            int count = getMenuCount(rawCount, totalMenuCount);

            Menu menu = new Menu(food, count);
            menuList.addMenu(menu);
            totalMenuCount += count;
        }
        return menuList;
    }

    private static Food getFood(String menuName, MenuList menuList) {
        Food menu = Food.getFoodByName(menuName);
        if (menuList.isExist(menu)) {
            throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
        }
        return menu;
    }

    private static int getMenuCount(String rawCount, int totalMenuCount) {
        int menuCount;
        try {
            menuCount = Parser.toInt(rawCount);
        } catch (NumberFormatException e) {
            throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
        }

        validateMenuCount(totalMenuCount, menuCount);

        return menuCount;
    }


    private static void validateMenuCount(int totalCount, int count) {
        if (count < 1 || totalCount + count > MAX_FOOD_COUNT) {
            throw new BusinessException(ErrorCode.INVALID_MENU_INPUT);
        }
    }

    private static int getDate(String rawDate) {
        int date;
        try {
            date = Parser.toInt(rawDate);
        } catch (NumberFormatException e) {
            throw new BusinessException(ErrorCode.INVALID_DATE_INPUT);
        }
        return date;
    }


}