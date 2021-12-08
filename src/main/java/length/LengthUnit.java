package length;

import lombok.Getter;

/**
 * Abbild der verschiedenen Masseinheiten
 * (s. <a href="https://de.wikipedia.org/wiki/L%C3%A4ngenma%C3%9F">Wikipedia</a>).
 */
public enum LengthUnit {

    FEET(0.3048),
    INCH(0.0254),
    MEILE(1.482),
    METER(1.0),
    YARD(0.9144);

    @Getter
    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }
}
