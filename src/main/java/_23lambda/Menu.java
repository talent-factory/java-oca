package _23lambda;

/**
 * Beispiel der Verwendung einer anonymen Klasse.
 */
@SuppressWarnings("all")
public class Menu {

    public static void main(String[] args) {

        Ingredient ingredient = new Ingredient();

        // Beispiel einer anonymen Klasse
        ingredient.prepare(new IngredientPreparation() {
            @Override
            public void cut() {
                System.out.println("Beispiel einer anonymen Klasse");
            }
        });

        // Beispiel einer anonymen Methode resp. Lambda-Ausdruck
        ingredient.prepare(() -> System.out.println("Beispiel eines Lambda Ausdruckes"));
    }

}
