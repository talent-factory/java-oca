package money;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNull;

class MoneyTest {

    @Test
    @DisplayName("Test: Money()")
    void testEmptyConstructor() {
        Money a = new Money();
        assertEquals(0.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
    @DisplayName("Test: Money(5.0)")
    void testSimpleValue() {
        Money a = new Money(5.0);
        assertEquals(5.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
    @DisplayName("Test: Money(5.0, Currency.EUR)")
    void testCompleteConstructor() {
        Money a = new Money(5.0, Currency.EUR);
        assertEquals(5.0, a.getAmount());
        assertEquals(Currency.EUR, a.getCurrency());
    }

    @Test
    void testAdd() {
        Money a = new Money(5.00);
        Money b = new Money(6.00);

        Money c = a.add(b);
        assertEquals(11.0, c.getAmount());
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    void testAddDifferentCurrencies() {
        Money b = new Money(5.00);
        Money a = new Money(6.00, Currency.EUR);

        Money c = a.add(b);
        assertEquals(11.6, c.getAmount(), 0.01);
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    void testAddEuros() {
        Money b = new Money(5.00, Currency.EUR);
        Money a = new Money(6.00, Currency.EUR);

        Money c = a.add(b);
        assertEquals(11.0, c.getAmount(), 0.01);
        assertEquals(Currency.EUR, c.getCurrency());
    }

    @Test
    void testRound() {
        Money b = new Money(5.123);
        assertEquals(5.12, b.getAmount());
    }

    @Test
    void testRound2() {
        Money b = new Money(5.125);
        assertEquals(5.13, b.getAmount());
    }

    @Test
    @DisplayName("Subtract money objects")
    void testSubtract() {
        Money a = new Money(5.00);
        Money b = new Money(2.00, Currency.EUR);

        Money c = a.sub(b);
        assertEquals(2.8, c.getAmount(), 0.01);
        assertEquals(Currency.CHF, c.getCurrency());
    }

    @Test
    @DisplayName("Keine Währung")
    void testNullValues() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Money b = new Money(5.00, null);
        });
    }

    @Test
    @DisplayName("No nagative amounts allowed")
    void testNegativeAmount() {
        MoneyException exception = assertThrows(MoneyException.class, () -> {
            Money b = new Money(-5);
        });
        assertEquals("Zero amount values not allowed.", exception.getMessage());
        assertEquals(0, exception.getMoney().getAmount());
        assertNull(exception.getMoney().getCurrency());
    }

}
