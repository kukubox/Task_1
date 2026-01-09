package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class IngredientTypeTest {

    private final String ingredientTypeName;
    private final IngredientType expectedIngredientType;

    public IngredientTypeTest(String ingredientTypeName, IngredientType expectedIngredientType) {
        this.ingredientTypeName = ingredientTypeName;
        this.expectedIngredientType = expectedIngredientType;
    }

    @Parameterized.Parameters
    public static Object[][] getIngredientTypes() {
        return new Object[][] {
                {"SAUCE", IngredientType.SAUCE},
                {"FILLING", IngredientType.FILLING}
        };
    }

    @Test
    public void valueOfShouldReturnCorrectIngredientType() {
        IngredientType actual = IngredientType.valueOf(ingredientTypeName);
        assertEquals(expectedIngredientType, actual);
    }
}