package _23lambda;

/**
 * Beispiel der Verwendung einer anonymen Klasse.
 */
public class Menu {

    public static void main(String[] args) {

        Ingredient ingredient = new Ingredient();
        ingredient.prepare(new IngredientPreparation() {
            @Override
            public void cut() {
                System.out.println("Schneiden der Zutaten");
            }
        });
    }
}
