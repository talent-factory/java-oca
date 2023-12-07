package _23lambda;

import lombok.Data;

/**
 * Einzelne Zutat eines Menus.
 */
@Data
public class Ingredient {

    private String name;

    public void prepare(IngredientPreparation ingredient) {
        ingredient.cut();
    }
}
