package money;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MoneyTest {

    @Test
    @DisplayName("Money()")
    void testEmptyConstructor() {
        Money a = new Money();

        assertEquals(0.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
    @DisplayName("Money(5.0)")
    void testSimpleValue() {
        Money a = new Money(5.0);

        assertEquals(5.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
    @DisplayName("Money(5.0, Currency.EUR)")
    void testCompleteConstructor() {
        Money a = new Money(5.0, Currency.EUR);

        assertEquals(5.0, a.getAmount());
        assertEquals(Currency.EUR, a.getCurrency());
    }

    @Test
    @DisplayName("5.00 CHF + 6.00 CHF")
    void testAdd() {
        Money a = new Money(5.00);
        Money b = new Money(6.00);
        Money c = a.add(b);

        assertEquals(11.0, c.getAmount());
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    @DisplayName("5.00 CHF + 6.00 EUR")
    void testAddDifferentCurrencies() {
        Money a = new Money(5.00);
        Money b = new Money(6.00, Currency.EUR);
        Money c = a.add(b);

        assertEquals(11.6, a.add(b).getAmount(), 0.01);
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    @DisplayName("5.00 EUR + 6.00 EUR")
    void testAddEuros() {
        Money b = new Money(5.00, Currency.EUR);
        Money a = new Money(6.00, Currency.EUR);
        Money c = a.add(b);

        assertEquals(11.0, c.getAmount(), 0.01);
        assertEquals(Currency.EUR, c.getCurrency());
    }

    @Test
    @DisplayName("round(5.123)")
    void testRound() {
        Money b = new Money(5.123);
        assertEquals(5.12, b.getAmount());
    }

    @Test
    @DisplayName("round(5.125)")
    void testRound2() {
        Money b = new Money(5.125);
        assertEquals(5.13, b.getAmount());
    }

    @Test
    @DisplayName("5.00 CHF - 2.00 EUR")
    void testSubtract() {
        Money a = new Money(5.00);
        Money b = new Money(2.00, Currency.EUR);
        Money c = a.sub(b);

        assertEquals(2.8, c.getAmount(), 0.01);
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    @DisplayName("Money(5.0, null)")
    void testNullValues() {
        Exception exception = assertThrows(NullPointerException.class,
                () -> new Money(5.00, null)
        );
        assertEquals("Currency must be defined.", exception.getMessage());
    }

    @Test
    @DisplayName("Money(-5.0)")
    void testNegativeAmount() {
        MoneyException exception = assertThrows(MoneyException.class,
                () -> new Money(-5)
        );

        assertEquals("Zero amount values not allowed.", exception.getMessage());
        assertEquals(0, exception.getMoney().getAmount());
        assertNull(exception.getMoney().getCurrency());
    }

}
