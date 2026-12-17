package ru.qaway.testng.lesson4_5.faildemo;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 3: одна строка с неверным ожиданием - падает только она (14 / 13 / 1).
 */
public class TriangleWrongRowFailDemoTest {

    @Test(description = "Check triangle type", dataProvider = "triangle")
    public void testTriangle(String input, String expected) {
        String result = Triangle.isTriangle(input);
        Assert.assertEquals(result, expected, "Input is " + expected);
    }

    @DataProvider
    public Object[][] triangle() {
        return new Object[][] {
                {"4 4 4", Triangle.EQUILATERAL},
                {"2147483647 2147483647 2147483647", Triangle.EQUILATERAL},
                {"1 1 1", Triangle.EQUILATERAL},

                {"5 4 4", Triangle.ISOSCELES},
                {"4 5 4", Triangle.ISOSCELES},
                {"4 4 5", Triangle.EQUILATERAL},
                {"5 2147483647 2147483647", Triangle.ISOSCELES},
                {"2147483647 5 2147483647", Triangle.ISOSCELES},
                {"2147483647 2147483647 5", Triangle.ISOSCELES},

                {"4 5 6", Triangle.TRIANGLE},

                {"4 5 20", Triangle.NOT_TRIANGLE},
                {"2 1 1", Triangle.NOT_TRIANGLE},
                {"1 2 1", Triangle.NOT_TRIANGLE},
                {"1 1 2", Triangle.NOT_TRIANGLE},
        };
    }
}
