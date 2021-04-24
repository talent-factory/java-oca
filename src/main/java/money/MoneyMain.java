package money;

public class MoneyMain {

    public static void main(String[] args) {

        Money money;
        Currency chf = null; // UI Eingelesen

        assert chf != null : "Die Währung darf nicht 'null' sein.";
        money = new Money(1.0, chf);

    }
}
