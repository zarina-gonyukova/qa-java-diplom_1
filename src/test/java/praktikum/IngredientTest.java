package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class IngredientTest {

    @Test
    public void constructorStoresNameCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "сырный соус", 15.5f);

        assertEquals("Название ингредиента должно совпадать с переданным в конструктор",
                "сырный соус",
                ingredient.getName());
    }

    @Test
    public void constructorStoresPriceCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.FILLING, "овощная котлета", 37.0f);

        assertEquals("Цена ингредиента должна совпадать с переданной в конструктор",
                37.0f,
                ingredient.getPrice(),
                0.0f);
    }

    @Test
    public void constructorStoresTypeCorrectly() {
        Ingredient ingredient = new Ingredient(IngredientType.SAUCE, "острый соус", 10.0f);

        assertEquals("Тип ингредиента должен совпадать с переданным в конструктор",
                IngredientType.SAUCE,
                ingredient.getType());
    }
}