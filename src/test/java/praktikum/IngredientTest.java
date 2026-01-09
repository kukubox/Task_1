package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {

    private final IngredientType type;
    private final String name;
    private final float price;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
    }

    @Parameterized.Parameters(name = "Тип: {0}, Название: {1}, Цена: {2}")
    public static Object[][] getTestData() {
        return new Object[][] {
                // Соусы с разными ценами
                {IngredientType.SAUCE, "Соус традиционный галактический", 15.0f}, // минимальная цена
                {IngredientType.SAUCE, "Соус фирменный космический", 80.5f}, // цена с дробной частью
                {IngredientType.SAUCE, "Соус с шипами Антарианского плоскоходца", 0.0f}, // нулевая цена
                {IngredientType.SAUCE, "Острый соус", 999.99f}, // максимальная цена (близкая к граничной)
                {IngredientType.SAUCE, "S", 1.0f}, // короткое название
                {IngredientType.SAUCE, "Очень длинное название соуса с пробелами и спецсимволами!", 50.0f}, // длинное название

                // Начинки с разными характеристиками
                {IngredientType.FILLING, "Говяжий метеорит (отбивная)", 300.0f}, // стандартная цена
                {IngredientType.FILLING, "Биокотлета из марсианской Магнолии", 424.0f}, // средняя цена
                {IngredientType.FILLING, "Филе Люминесцентного тетраодонтимформа", 1000.0f}, // высокая цена
                {IngredientType.FILLING, "Сыр", 0.01f}, // минимальная положительная цена
                {IngredientType.FILLING, "Веганская начинка", 0.0f}, // нулевая цена для начинки
                {IngredientType.FILLING, "Начинка с цифрами 123", 150.75f}, // название с цифрами
                {IngredientType.FILLING, "a", 10.0f}, // очень короткое название
        };
    }

    @Test
    public void testGetPrice() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Цена должна соответствовать значению из конструктора", price, ingredient.getPrice(), 0.001f);
    }

    @Test
    public void testGetName() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Название должно соответствовать значению из конструктора", name, ingredient.getName());
    }

    @Test
    public void testGetType() {
        Ingredient ingredient = new Ingredient(type, name, price);
        assertEquals("Тип должен соответствовать значению из конструктора", type, ingredient.getType());
    }

    @Test
    public void testConstructorInitializesFields() {
        Ingredient ingredient = new Ingredient(type, name, price);

        assertNotNull("Тип ингредиента не должен быть null", ingredient.getType());
        assertNotNull("Название ингредиента не должно быть null", ingredient.getName());
        assertTrue("Цена ингредиента должна быть >= 0", ingredient.getPrice() >= 0);
    }
}