package migros;

import lombok.Data;
import money.Money;

@Data
public abstract class Product {

    // Eigenschaften

    // Marke des Produktes
    private String brand;
    
    // Aktueller Preis des Produktes
    private final Money price;


    // Konstruktor

    public Product(Money price) {
        this.price = price;
    }


    // Methoden
}
