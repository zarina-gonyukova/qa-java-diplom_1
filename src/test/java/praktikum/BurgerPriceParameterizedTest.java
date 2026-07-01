package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(Parameterized.class)
public class BurgerPriceParameterizedTest {

    private final float bunPrice;
    private final float saucePrice;
    private final float fillingPrice;
    private final float expected;

    public BurgerPriceParameterizedTest(float bunPrice, float saucePrice, float fillingPrice, float expected) {
        this.bunPrice = bunPrice;
        this.saucePrice = saucePrice;
        this.fillingPrice = fillingPrice;
        this.expected = expected;
    }

    @Parameterized.Parameters(name = "bun={0}, sauce={1}, filling={2} => expected={3}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {100.0f, 100.0f, 100.0f, 400.0f},
                {200.0f, 200.0f, 200.0f, 800.0f},
                {300.0f, 300.0f, 300.0f, 1200.0f},
        });
    }

    @Test
    public void burgerPriceIsCalculatedCorrectly() {
        Burger burger = new Burger();

        Bun bunMock = Mockito.mock(Bun.class);
        when(bunMock.getPrice()).thenReturn(bunPrice);
        burger.setBuns(bunMock);

        Ingredient sauceMock = Mockito.mock(Ingredient.class);
        when(sauceMock.getType()).thenReturn(IngredientType.SAUCE);
        when(sauceMock.getPrice()).thenReturn(saucePrice);

        Ingredient fillingMock = Mockito.mock(Ingredient.class);
        when(fillingMock.getType()).thenReturn(IngredientType.FILLING);
        when(fillingMock.getPrice()).thenReturn(fillingPrice);

        burger.addIngredient(sauceMock);
        burger.addIngredient(fillingMock);

        assertEquals(expected, burger.getPrice(), 0.0001f);
    }
}