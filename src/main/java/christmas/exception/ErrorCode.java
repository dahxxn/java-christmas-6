package christmas.exception;


public enum ErrorCode {
    INTERNAL_ERROR("예기치 못한 오류가 발생했습니다."),

    INVALID_DATE_INPUT("유효하지 않은 날짜입니다. 다시 입력해 주세요."),
    INVALID_MENU_INPUT("유효하지 않은 주문입니다. 다시 입력해 주세요.");

    private final String message;
    private final String header = "[ERROR] ";

    ErrorCode(String message) {
        this.message = message;
    }

    public String message() {
        return header + message;
    }
}
