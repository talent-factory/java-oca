package migros;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import money.Money;

import java.util.Date;

public abstract class Food extends Product {

    // Verfallsdatum des Produktes
    @Getter @Setter
    private Date date;

    public Food(Money price) {
        super(price);
    }
}
