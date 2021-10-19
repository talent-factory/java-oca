import money.Currency;
import money.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoneyTest {

    private Money money;

    @BeforeEach
    void setUp() {
        money = new Money();
    }

    @Test
    void testConstructor() {
        assertEquals(0.0, money.getAmount());
        assertEquals(Currency.CHF, money.getCurrency());
    }

    @Test
    void testInitialCHF() {
        money = new Money(5.5);
        assertEquals(5.5, money.getAmount());
        assertEquals(Currency.CHF, money.getCurrency());
    }

    @Test
    void testOtherCurrency() {
        money = new Money(7.5, Currency.EUR);
        assertEquals(7.5, money.getAmount());
        assertEquals(Currency.EUR, money.getCurrency());
    }

    @Test
    void addTwoCHFObjects() {
        Money a = new Money(5.0); // CHF
        Money b = new Money(6.0); // CHF

        assertEquals(11.0, a.add(b).getAmount());
        assertEquals(Currency.CHF, money.getCurrency());
    }

    @Test
    void addTwoDifferentObjects() {
        Money a = new Money(5.0); // CHF
        Money b = new Money(6.0, Currency.EUR);

        assertEquals(11.6, a.add(b).getAmount());
        assertEquals(Currency.CHF, money.getCurrency());
    }
}
