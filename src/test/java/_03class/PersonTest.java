package _03class;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PersonTest {

    private Person person;
    private final String firstName = "Max";
    private final String lastName = "Mustermann";
    private final LocalDate validBirthDate = LocalDate.of(2000, 1, 1);

    @BeforeEach
    void setUp() {
        person = new Person(firstName, lastName);
    }

    @Test
    @DisplayName("Constructor should set firstName and lastName correctly")
    void constructorShouldSetFirstNameAndLastNameCorrectly() {
        // Assert
        assertThat(person.getFirstName(), is(firstName));
        assertThat(person.getLastName(), is(lastName));
        assertThat(person.getBirthDate(), is(nullValue()));
    }

    @Test
    @DisplayName("getAge should return 0 when birthDate is null")
    void getAgeShouldReturnZeroWhenBirthDateIsNull() {
        // Assert
        assertThat(person.getAge(), is(0));
    }

    @Test
    @DisplayName("getAge should calculate age correctly when birthDate is set")
    void getAgeShouldCalculateAgeCorrectlyWhenBirthDateIsSet() {
        // Arrange
        int expectedAge = LocalDate.now().getYear() - 2000;
        person.setBirthDate(validBirthDate);

        // Assert
        assertThat(person.getAge(), is(expectedAge));
    }

    @Test
    @DisplayName("setBirthDate should set birthDate correctly")
    void setBirthDateShouldSetBirthDateCorrectly() {
        // Act
        person.setBirthDate(validBirthDate);

        // Assert
        assertThat(person.getBirthDate(), is(validBirthDate));
    }

    @Test
    @DisplayName("setBirthDate should throw IllegalArgumentException when birthDate is in the future")
    void setBirthDateShouldThrowExceptionWhenBirthDateIsInTheFuture() {
        // Arrange
        LocalDate futureBirthDate = LocalDate.now().plusDays(1);

        // Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () ->
                person.setBirthDate(futureBirthDate)
        );

        assertThat(exception.getMessage(), is("BithDate must not be in the future"));
    }

    @Test
    @DisplayName("setBirthDate should throw NullPointerException when birthDate is null")
    void setBirthDateShouldThrowExceptionWhenBirthDateIsNull() {
        // Act & Assert
        assertThrows(NullPointerException.class, () ->
                person.setBirthDate(null)
        );
    }

    @Test
    @DisplayName("equals and hashCode should work correctly")
    void equalsAndHashCodeShouldWorkCorrectly() {
        // Arrange
        Person samePerson = new Person(firstName, lastName);
        Person differentPerson = new Person("John", "Doe");

        person.setBirthDate(validBirthDate);
        samePerson.setBirthDate(validBirthDate);

        // Assert
        assertThat(person, is(equalTo(samePerson)));
        assertThat(person.hashCode(), is(samePerson.hashCode()));
        assertThat(person, is(not(equalTo(differentPerson))));
    }

    @Test
    @DisplayName("toString should include all relevant fields")
    void toStringShouldIncludeAllRelevantFields() {
        // Arrange
        person.setBirthDate(validBirthDate);
        String personString = person.toString();

        // Assert
        assertThat(personString, allOf(
                containsString("firstName=" + firstName),
                containsString("lastName=" + lastName),
                containsString("birthDate=" + validBirthDate),
                containsString("age=" + person.getAge())
        ));
    }
}
