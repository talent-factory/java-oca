package money;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MoneyTest {

    @Test
    void testEmptyConstructor() {
        Money a = new Money();
        assertEquals(0.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
    void testSimpleValue() {
        Money a = new Money(5.0);
        assertEquals(5.0, a.getAmount());
        assertEquals(Currency.CHF, a.getCurrency());
    }

    @Test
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
}
