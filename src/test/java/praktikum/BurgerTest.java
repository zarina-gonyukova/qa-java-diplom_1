package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

public class BurgerTest {

    private Burger burger;

    @Before
    public void setUp() {
        burger = new Burger();

        Bun bunMock = Mockito.mock(Bun.class);
        when(bunMock.getName()).thenReturn("black bun");
        when(bunMock.getPrice()).thenReturn(100.0f);

        burger.setBuns(bunMock);
    }

    @Test
    public void setBunsChangesReceipt() {
        Bun newBun = Mockito.mock(Bun.class);
        when(newBun.getName()).thenReturn("white bun");
        when(newBun.getPrice()).thenReturn(200.0f);

        burger.setBuns(newBun);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== white bun ====)"));
    }

    @Test
    public void addHotSauceAddsSauceToReceipt() {
        Ingredient sauceMock = Mockito.mock(Ingredient.class);
        when(sauceMock.getType()).thenReturn(IngredientType.SAUCE);
        when(sauceMock.getName()).thenReturn("hot sauce");
        when(sauceMock.getPrice()).thenReturn(100.0f);

        burger.addIngredient(sauceMock);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= sauce hot sauce ="));
    }

    @Test
    public void addCutletAddsFillingToReceipt() {
        Ingredient fillingMock = Mockito.mock(Ingredient.class);
        when(fillingMock.getType()).thenReturn(IngredientType.FILLING);
        when(fillingMock.getName()).thenReturn("cutlet");
        when(fillingMock.getPrice()).thenReturn(100.0f);

        burger.addIngredient(fillingMock);

        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("= filling cutlet ="));
    }

    @Test
    public void removeIngredientRemovesDinosaurFromReceipt() {
        Ingredient firstMock = Mockito.mock(Ingredient.class);
        when(firstMock.getType()).thenReturn(IngredientType.SAUCE);
        when(firstMock.getName()).thenReturn("sour cream");
        when(firstMock.getPrice()).thenReturn(200.0f);

        Ingredient secondMock = Mockito.mock(Ingredient.class);
        when(secondMock.getType()).thenReturn(IngredientType.FILLING);
        when(secondMock.getName()).thenReturn("dinosaur");
        when(secondMock.getPrice()).thenReturn(200.0f);

        burger.addIngredient(firstMock);
        burger.addIngredient(secondMock);

        burger.removeIngredient(1);

        String receipt = burger.getReceipt();

        assertFalse(receipt.contains("dinosaur"));
    }

    @Test
    public void moveIngredientChangesOrder() {
        Ingredient firstMock = Mockito.mock(Ingredient.class);
        when(firstMock.getType()).thenReturn(IngredientType.SAUCE);
        when(firstMock.getName()).thenReturn("chili sauce");
        when(firstMock.getPrice()).thenReturn(300.0f);

        Ingredient secondMock = Mockito.mock(Ingredient.class);
        when(secondMock.getType()).thenReturn(IngredientType.FILLING);
        when(secondMock.getName()).thenReturn("cutlet");
        when(secondMock.getPrice()).thenReturn(100.0f);

        Ingredient thirdMock = Mockito.mock(Ingredient.class);
        when(thirdMock.getType()).thenReturn(IngredientType.FILLING);
        when(thirdMock.getName()).thenReturn("sausage");
        when(thirdMock.getPrice()).thenReturn(300.0f);

        burger.addIngredient(firstMock);
        burger.addIngredient(secondMock);
        burger.addIngredient(thirdMock);

        burger.moveIngredient(2, 0);

        String receipt = burger.getReceipt();

        assertTrue(receipt.indexOf("sausage") < receipt.indexOf("chili sauce"));
    }

    @Test
    public void getReceiptContainsBlackBun() {
        String receipt = burger.getReceipt();

        assertTrue(receipt.contains("(==== black bun ====)"));
    }
}