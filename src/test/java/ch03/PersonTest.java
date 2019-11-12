package ch03;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@SuppressWarnings("all")
class PersonTest {

    private Person person;

    @BeforeEach
    void setUp() {
        person = new Person();
    }

    @Test
    void getFirstName() {
        person.setFirstName("Daniel");
        assertEquals("Daniel", person.getFirstName());
    }

    @Test
    void getFirstNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> person.setFirstName(null));
    }

    @Test
    void getLastName() {
        person.setLastName("Senften");
        assertEquals("Senften", person.getLastName());
    }

    @Test
    void getLastNameNull() {
        assertThrows(IllegalArgumentException.class,
                () -> person.setLastName(null));
    }

    @Test
    void testConstructor() {
        person = new Person("Peter", "Müller");
        assertEquals("Peter", person.getFirstName());
        assertEquals("Müller", person.getLastName());
    }

    @Test
    void testNullConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            person = new Person("Peter", null);
            person = new Person(null, "Müller");
            person = new Person(null, null);
        });
    }
}
