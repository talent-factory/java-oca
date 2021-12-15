package length;

import lombok.Data;
import lombok.NonNull;

/**
 * Mit dieser Klasse wollen wir ein beliebiges Längenmass
 * (s. <a href="https://de.wikipedia.org/wiki/L%C3%A4ngenma%C3%9F">Wikipedia</a> abbilden.
 */
@Data
public class Length implements Comparable<Length> {

    /**
     * Interne Repräsentation der Länge.
     */
    private final double length;

    /**
     * Einheit des Längenobjektes.
     */
    private final LengthUnit unit;

    /**
     * Erstellen eines neuen Längenmasses mit den gewünschten Parametern. Mit
     * diesem Null-Argument-Konstruktor wird ein neues Objekt der Länge `0 Meter`
     * instanziiert.
     */
    public Length() {
        this(0, LengthUnit.METER);
    }

    /**
     * Erstellen eines neuen Längenmasses mit den gewünschten Parametern. Ein
     * Längenmass kann sowohl negative, als auch positive Werte beinhalten. Als
     * Einheit wird in diesem Fall `Meter` angenommen;
     *
     * @param length Längenmass im der gewünschten Einheit
     */
    public Length(double length) {
        this(length, LengthUnit.METER);
    }

    /**
     * Erstellen eines neuen Längenmasses mit den gewünschten Parametern. Ein
     * Längenmass kann sowohl negative, als auch positive Werte beinhalten.
     *
     * @param length Längenmass im der gewünschten Einheit
     * @param unit   Einheit unseres Längenmasses
     */
    public Length(double length, @NonNull LengthUnit unit) {
        this.length = length;
        this.unit = unit;
    }

    /**
     * Zusammenzählen zweier Längenobjekte.
     *
     * @param other Zu addierendes Objekt
     * @return Resultat der Addition
     */
    public Length add(Length other) {
        if (length != other.getLength())
            return new Length(
                    length * unit.getConversionFactor() +
                            other.length * other.unit.getConversionFactor(),
                    LengthUnit.METER);
        return new Length(length + other.length, unit);
    }

    @Override
    public int compareTo(Length o) {
        return 0;
    }
}
