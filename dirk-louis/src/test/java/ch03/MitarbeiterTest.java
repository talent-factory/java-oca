package ch03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MitarbeiterTest {

    private Mitarbeiter mitarbeiter;

    @BeforeEach
    void setUp() {
        mitarbeiter = new Mitarbeiter("Müller", "Peter");
    }

    @Test
    void getSalary() {
        int salary = mitarbeiter.getSalary();
        assertEquals(5000, salary);
    }

    @Test
    void testToString() {
        String toString = mitarbeiter.toString();
        assertEquals("Mitarbeiter(lastName=Müller, firstName=Peter, salary=5000)", toString);
    }
}
