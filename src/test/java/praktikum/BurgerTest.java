package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.assertFalse;
import static org.mockito.Mockito.when;

public class BurgerTest {

    private Burger burger;
    private Bun bun;

    @Before
    public void setUp() {
        burger = new Burger();
        bun = new Bun("пшеничная булочка", 40.0f);
        burger.setBuns(bun);
    }

    @Test
    public void setBunsChangesReceipt() {
        Bun newBun = new Bun("булочка с кунжутом", 55.0f);

        burger.setBuns(newBun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== булочка с кунжутом ====)"));
    }

    @Test
    public void addIngredientAddsIngredientToReceipt() {
        Ingredient sauce = new Ingredient(IngredientType.SAUCE, "сырный соус", 15.0f);
        Ingredient filling = new Ingredient(IngredientType.FILLING, "овощная котлета", 30.0f);

        burger.addIngredient(sauce);
        burger.addIngredient(filling);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce сырный соус ="));
        assertTrue(receipt.contains("= filling овощная котлета ="));
    }

    @Test
    public void removeIngredientRemovesIngredientFromReceipt() {
        Ingredient first = new Ingredient(IngredientType.SAUCE, "томатный соус", 10.0f);
        Ingredient second = new Ingredient(IngredientType.FILLING, "говяжья котлета", 80.0f);
        Ingredient third = new Ingredient(IngredientType.FILLING, "сыр", 25.0f);

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);

        burger.removeIngredient(1);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce томатный соус ="));
        assertTrue(receipt.contains("= filling сыр ="));
        assertFalse(receipt.contains("говяжья котлета"));
    }

    @Test
    public void moveIngredientChangesOrderInReceipt() {
        Ingredient first = new Ingredient(IngredientType.SAUCE, "чесночный соус", 12.0f);
        Ingredient second = new Ingredient(IngredientType.FILLING, "куриная котлета", 60.0f);
        Ingredient third = new Ingredient(IngredientType.FILLING, "маринованный огурец", 8.0f);

        burger.addIngredient(first);
        burger.addIngredient(second);
        burger.addIngredient(third);

        burger.moveIngredient(2, 0);

        String receipt = burger.getReceipt();

        assertTrue(receipt.indexOf("маринованный огурец") < receipt.indexOf("чесночный соус"));
        assertTrue(receipt.indexOf("чесночный соус") < receipt.indexOf("куриная котлета"));
    }

    @Test
    public void getPriceCountsTwoBunsAndIngredients() {
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "чесночный соус", 12.0f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "куриная котлета", 60.0f));

        float expected = 2 * bun.getPrice() + 12.0f + 60.0f;

        assertEquals(expected, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getPriceWithoutIngredientsCountsOnlyTwoBuns() {
        float expected = 2 * bun.getPrice();

        assertEquals(expected, burger.getPrice(), 0.0001f);
    }

    @Test
    public void getPriceUsesMockedValues() {
        Burger mockedBurger = new Burger();

        Bun bunMock = Mockito.mock(Bun.class);
        when(bunMock.getPrice()).thenReturn(50.0f);
        mockedBurger.setBuns(bunMock);

        Ingredient sauceMock = Mockito.mock(Ingredient.class);
        when(sauceMock.getPrice()).thenReturn(10.0f);

        Ingredient fillingMock = Mockito.mock(Ingredient.class);
        when(fillingMock.getPrice()).thenReturn(20.5f);

        mockedBurger.addIngredient(sauceMock);
        mockedBurger.addIngredient(fillingMock);

        float expected = 2 * 50.0f + 10.0f + 20.5f;

        assertEquals(expected, mockedBurger.getPrice(), 0.0001f);
    }

    @Test
    public void getReceiptContainsAllMainParts() {
        burger.addIngredient(new Ingredient(IngredientType.SAUCE, "острый соус", 10.0f));
        burger.addIngredient(new Ingredient(IngredientType.FILLING, "котлета из нута", 55.0f));

        String receipt = burger.getReceipt();
        float expectedPrice = burger.getPrice();

        assertTrue(receipt.contains("(==== пшеничная булочка ====)"));
        assertTrue(receipt.contains("= sauce острый соус ="));
        assertTrue(receipt.contains("= filling котлета из нута ="));
        assertTrue(receipt.contains(String.format("Price: %f", expectedPrice)));
    }
}