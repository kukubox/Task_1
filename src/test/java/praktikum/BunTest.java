package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class BunTest {

    private static final float DELTA = 0.001f;

    private final String name;
    private final float price;

    public BunTest(String name, float price) {
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "Тестирование булки: {0} с ценой {1}")
    public static Object[][] getBunData() {
        return new Object[][] {
                {"Краторная булка N-200i", 1255f},
                {"Флюоресцентная булка R2-D3", 988f},
                {"Краторная булка N-200i", -1255f},
                {"Флюоресцентная булка R2-D3", 0f},
                {"", 1255f},
                {null, 1255f}
        };
    }

    // Тесты на метод getName
    @Test
    public void testGetNameReturnsCorrectValue() {
        Bun bun = new Bun(name, price);
        assertEquals(name, bun.getName());
    }

    // Параметризованный тест на метод getPrice
    @Test
    public void testGetPrice() {
        Bun bun = new Bun(name, price);
        assertEquals("Неверная цена для булки: " + name, price, bun.getPrice(), DELTA);
    }

    // Дополнительные тесты для edge cases (не параметризованные)

    @Test
    public void testGetNameWhenNameIsNull() {
        Bun bun = new Bun(null, 1255f);
        assertNull(bun.getName());
    }

    @Test
    public void testGetNameWithEmptyString() {
        Bun bun = new Bun("", 1255f);
        assertEquals("", bun.getName());
    }
}