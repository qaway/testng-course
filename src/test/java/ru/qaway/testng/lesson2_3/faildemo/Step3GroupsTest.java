package ru.qaway.testng.lesson2_3.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 3: зависимость от групп. testNotTriangle пропущен (SKIPPED).
 * Порядок: testEquilateralTriangle, testIsoscelesTriangle, testTriangle, testNotTriangle.
 */
public class Step3GroupsTest {

    @Test(description = "Check input is triangle", groups = "triangle")
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }

    @Test(description = "Check input is equilateral triangle", groups = "triangle.spec")
    public void testEquilateralTriangle() {
        // Неверные данные: 4 5 6 - не равносторонний треугольник
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.EQUILATERAL, "Input is equilateral triangle");
    }

    @Test(description = "Check input is isosceles triangle", groups = "triangle.spec")
    public void testIsoscelesTriangle() {
        String result = Triangle.isTriangle("4 6 6");
        Assert.assertEquals(result, Triangle.ISOSCELES, "Input is isosceles triangle");
    }

    @Test(description = "Check input is not triangle", dependsOnGroups = "triangle.*")
    public void testNotTriangle() {
        String result = Triangle.isTriangle("4 5 20");
        Assert.assertEquals(result, Triangle.NOT_TRIANGLE, "Input is not triangle");
    }
}
