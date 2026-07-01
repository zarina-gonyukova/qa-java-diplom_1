package praktikum;

import org.junit.Test;

import java.util.List;

import static org.junit.Assert.*;

public class DatabaseTest {

    @Test
    public void availableBunsReturnsExpectedBuns() {
        Database database = new Database();

        List<Bun> buns = database.availableBuns();

        assertFalse("Список булочек не должен быть пустым", buns.isEmpty());
        assertEquals("В базе должно быть три булки", 3, buns.size());

        Bun first = buns.get(0);
        Bun second = buns.get(1);
        Bun third = buns.get(2);

        assertEquals("black bun", first.getName());
        assertEquals(100.0f, first.getPrice(), 0.0f);

        assertEquals("white bun", second.getName());
        assertEquals(200.0f, second.getPrice(), 0.0f);

        assertEquals("red bun", third.getName());
        assertEquals(300.0f, third.getPrice(), 0.0f);
    }

    @Test
    public void availableIngredientsReturnsExpectedList() {
        Database database = new Database();

        List<Ingredient> ingredients = database.availableIngredients();

        assertFalse("Список ингредиентов не должен быть пустым", ingredients.isEmpty());
        assertEquals("В базе должно быть шесть ингредиентов", 6, ingredients.size());

        Ingredient hotSauce = ingredients.get(0);
        Ingredient sourCream = ingredients.get(1);
        Ingredient chiliSauce = ingredients.get(2);
        Ingredient cutlet = ingredients.get(3);
        Ingredient dinosaur = ingredients.get(4);
        Ingredient sausage = ingredients.get(5);

        assertEquals("hot sauce", hotSauce.getName());
        assertEquals(IngredientType.SAUCE, hotSauce.getType());
        assertEquals(100.0f, hotSauce.getPrice(), 0.0f);

        assertEquals("sour cream", sourCream.getName());
        assertEquals(IngredientType.SAUCE, sourCream.getType());
        assertEquals(200.0f, sourCream.getPrice(), 0.0f);

        assertEquals("chili sauce", chiliSauce.getName());
        assertEquals(IngredientType.SAUCE, chiliSauce.getType());
        assertEquals(300.0f, chiliSauce.getPrice(), 0.0f);

        assertEquals("cutlet", cutlet.getName());
        assertEquals(IngredientType.FILLING, cutlet.getType());
        assertEquals(100.0f, cutlet.getPrice(), 0.0f);

        assertEquals("dinosaur", dinosaur.getName());
        assertEquals(IngredientType.FILLING, dinosaur.getType());
        assertEquals(200.0f, dinosaur.getPrice(), 0.0f);

        assertEquals("sausage", sausage.getName());
        assertEquals(IngredientType.FILLING, sausage.getType());
        assertEquals(300.0f, sausage.getPrice(), 0.0f);
    }
}