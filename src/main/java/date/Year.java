package date;

import lombok.Getter;

@Getter
public class Year {

    private int year;

    /**
     * Erstellen eines neuen Jahr Objektes, wobei ein Jahr im Bereich
     * 1900 - 2020 liegen muss.
     *
     * @param year Jahreszahl
     */
    public Year(int year) {
        if (year < 1900 || year > 2020)
            throw new IllegalArgumentException("Year must be in the range 1900 - 2020");
        this.year = year;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Year year1 = (Year) o;

        return year == year1.year;
    }

    @Override
    public int hashCode() {
        return year;
    }
}
