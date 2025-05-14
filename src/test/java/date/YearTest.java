package date;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class YearTest {

    private Year year;

    @BeforeEach
    void setUp() {
    }

    @Test
    public void newYear1900() {
        year = new Year(1900);
        assertEquals(1900, year.getYear(), "Jahr sollte 1900 sein");
        assertNotNull(year.toString(), "toString sollte nicht null sein");
    }

    @Test
    public void newYear2020() {
        year = new Year(2020);
        assertEquals(2020, year.getYear(), "Jahr sollte 2020 sein");
        // Teste Gleichheit mit einem anderen Jahr-Objekt mit dem gleichen Wert
        Year sameYear = new Year(2020);
        assertEquals(year, sameYear, "Jahr-Objekte mit gleichem Wert sollten gleich sein");
    }

    @Test
    public void newYear1899() {
        assertThrows(IllegalArgumentException.class,
                () -> {
                    year = new Year(1899);
                });
    }

    @Test
    public void newYear2021() {
        assertThrows(IllegalArgumentException.class,
                () -> {
                    year = new Year(2021);
                });
    }
}
