package migros;

import money.Money;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.awt.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FridgeTest {

    // Deklarieren des zu testenden Objektes
    private Fridge fridge;

    @BeforeEach
    void setUp() {
        fridge = new Fridge();
    }

    @Test
    void add() {
        Food beer = new Beer(new Money());
        fridge.add(beer);

        assertTrue(fridge.contains(beer));
    }

    @Test
    void count() {
        Beer beer1 = new Beer(new Money());
        beer1.setAmount(3);

        fridge.add(beer1);
        assertEquals(1, fridge.count(beer1));

        Food milk = new Milk(new Money());
        assertEquals(0, fridge.count(milk));

        Beer beer2 = new Beer(new Money());
        beer2.setAmount(5);
        fridge.add(beer2);
        assertEquals(1, fridge.count(beer2));
    }

    @Test
    @DisplayName("Testen von 1x3dl Bier")
    void count1() {
        Beer beer = new Beer(new Money());
        beer.setAmount(3);

        fridge.add(beer);
        assertEquals(1, fridge.count(beer));
    }

    @Test
    @DisplayName("Testen von 2x3dl Bier")
    void count2() {
        Beer beer1 = new Beer(new Money());
        beer1.setAmount(3);

        Beer beer2 = new Beer(new Money());
        beer2.setAmount(3);

        fridge.add(beer1);
        fridge.add(beer2);

        assertEquals(2, fridge.count(beer1));
    }

    @Test
    void setTemperature() {
    }
}
