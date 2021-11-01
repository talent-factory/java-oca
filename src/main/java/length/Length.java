package length;

import lombok.Getter;
import lombok.ToString;
import org.jetbrains.annotations.NotNull;

/**
 * Mit dieser Klasse wollen wir ein beliebiges Längenmass
 * (s. <a href="https://de.wikipedia.org/wiki/L%C3%A4ngenma%C3%9F">Wikipedia</a> abbilden.
 */
@Getter
@ToString
public class Length {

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
    public Length(double length, @NotNull LengthUnit unit) {
        this.length = length;
        this.unit = unit;
    }

}
