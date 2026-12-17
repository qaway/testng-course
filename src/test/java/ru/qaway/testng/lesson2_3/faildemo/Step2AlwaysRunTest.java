package ru.qaway.testng.lesson2_3.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 2: неверные данные во втором тесте + alwaysRun у третьего.
 * Итог: Total tests run: 4, Passes: 2, Failures: 1, Skips: 1
 */
public class Step2AlwaysRunTest {

    @Test(description = "Check input is triangle")
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }

    @Test(description = "Check input is equilateral triangle",
            dependsOnMethods = "testTriangle")
    public void testEquilateralTriangle() {
        // Неверные данные: 4 5 6 - не равносторонний треугольник
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.EQUILATERAL, "Input is equilateral triangle");
    }

    @Test(description = "Check input is isosceles triangle",
            dependsOnMethods = "testEquilateralTriangle", alwaysRun = true)
    public void testIsoscelesTriangle() {
        String result = Triangle.isTriangle("4 6 6");
        Assert.assertEquals(result, Triangle.ISOSCELES, "Input is isosceles triangle");
    }

    @Test(description = "Check input is not triangle",
            dependsOnMethods = {"testEquilateralTriangle", "testIsoscelesTriangle"})
    public void testNotTriangle() {
        String result = Triangle.isTriangle("4 5 20");
        Assert.assertEquals(result, Triangle.NOT_TRIANGLE, "Input is not triangle");
    }
}
