package migros;

import lombok.Getter;
import lombok.Setter;
import money.Money;
import org.jetbrains.annotations.NotNull;

public class Beer extends Food {

    @Getter
    @Setter
    private int amount;

    public Beer(Money price) {
        super(price);
    }

    @Override
    public boolean equals(Object o) {
        return amount == ((Beer) o).getAmount();
    }

}
