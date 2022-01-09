package money;

import lombok.Getter;

public class MoneyException extends RuntimeException {

    @Getter
    private final Money money;

    public MoneyException(String message, Money money) {
        super(message);
        this.money = money;
    }
}
