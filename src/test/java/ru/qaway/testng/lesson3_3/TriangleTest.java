package ru.qaway.testng.lesson3_3;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Итоговый TriangleTest из урока 1.4 (3 запускаемых теста).
 */
public class TriangleTest {

    @Test(description = "Check input is triangle", priority = 0)
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }

    @Test(description = "Check input is equilateral triangle", priority = 1)
    public void testEquilateralTriangle() {
        String result = Triangle.isTriangle("4 4 4");
        Assert.assertEquals(result, Triangle.EQUILATERAL, "Input is equilateral triangle");
    }

    @Test(description = "Check input is isosceles triangle", priority = 2, enabled = false)
    public void testIsoscelesTriangle() {
        String result = Triangle.isTriangle("4 6 6");
        Assert.assertEquals(result, Triangle.ISOSCELES, "Input is isosceles triangle");
    }

    @Test(description = "Check input is not triangle", priority = 3)
    public void testNotTriangle() {
        String result = Triangle.isTriangle("4 5 20");
        Assert.assertEquals(result, Triangle.NOT_TRIANGLE, "Input is not triangle");
    }
}
