package christmas.view;


import static christmas.constant.Constant.END_OF_DATE;
import static christmas.constant.Constant.START_OF_DATE;

import camp.nextstep.edu.missionutils.Console;
import christmas.exception.BusinessException;
import christmas.exception.ErrorCode;
import christmas.exception.GlobalExceptionHandler;
import christmas.util.Parser;
import christmas.util.Validator;

public class InputView {
    private static final String INPUT_DATE_MESSAGE = "12월 중 식당 예상 방문 날짜는 언제인가요? (숫자만 입력해 주세요!)";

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