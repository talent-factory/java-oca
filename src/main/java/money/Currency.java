package money;

import lombok.Getter;

/**
 * Abbild aller definierten Währungen.
 */
public enum Currency {
    EUR(1.1),
    CHF(1.0),
    USD(0.9),
    GBP(1.29);

    @Getter
    private final double currencyRate;

    Currency(double currencyRate) {
        this.currencyRate = currencyRate;
    }

}
