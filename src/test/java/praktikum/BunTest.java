package praktikum;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class BunTest {

    @Test
    public void constructorSavesName() {
        Bun bun = new Bun("булочка с маком", 79.9f);
        assertEquals("Имя булочки должно совпадать с переданным в конструктор",
                "булочка с маком",
                bun.getName());
    }

    @Test
    public void constructorSavesPrice() {
        Bun bun = new Bun("ржаная булочка", 42.0f);
        assertEquals("Цена булочки должна совпадать с переданной в конструктор",
                42.0f,
                bun.getPrice(),
                0.0f);
    }
}