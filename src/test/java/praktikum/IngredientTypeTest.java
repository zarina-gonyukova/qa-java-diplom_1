package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;

public class IngredientTypeTest {

    @Test
    public void ingredientTypeHasSauceAndFilling() {
        IngredientType[] expected = {IngredientType.SAUCE, IngredientType.FILLING};

        IngredientType[] actual = IngredientType.values();

        assertArrayEquals("Должны существовать только типы SAUCE и FILLING в таком порядке",
                expected,
                actual);
    }
}