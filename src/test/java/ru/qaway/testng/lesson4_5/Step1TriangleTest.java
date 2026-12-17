package ru.qaway.testng.lesson4_5;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 1: один тест вместо четырёх, 4 набора данных.
 */
public class Step1TriangleTest {

    @Test(description = "Check triangle type", dataProvider = "triangle")
    public void testTriangle(String input, String expected) {
        String result = Triangle.isTriangle(input);
        Assert.assertEquals(result, expected, "Input is " + expected);
    }

    @DataProvider
    public Object[][] triangle() {
        return new Object[][] {
                {"4 4 4", Triangle.EQUILATERAL},
                {"4 5 4", Triangle.ISOSCELES},
                {"4 5 6", Triangle.TRIANGLE},
                {"4 5 20", Triangle.NOT_TRIANGLE},
        };
    }
}
