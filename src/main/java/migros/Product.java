package migros;

import _26class.Money;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Allgemeine Definition eines Produktes.
 */
@Data
@NoArgsConstructor
public abstract class Product {

    // Eigenschaften

    // Marke des Produktes
    protected Brand brand;

    // Aktueller Preis des Produktes
    protected Money price;


    // Konstruktor

    /**
     * Erstellen eines neuen Produktes, wobei dies immer nur in einer Unterklasse
     * möglich sein wird.
     *
     * @param brand Hersteller des Produktes
     * @param price aktueller Preis
     */
    public Product(Brand brand, Money price) {
        this.brand = brand;
        this.price = price;
    }

    // Methoden

}
