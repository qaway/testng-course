package ru.qaway.testng.lesson1_4;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 3: @Test над тремя методами из четырёх. Запустится 3 теста.
 */
public class Step3MethodAnnotationTest {

    @Test
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }

    @Test
    public void testEquilateralTriangle() {
        String result = Triangle.isTriangle("4 4 4");
        Assert.assertEquals(result, Triangle.EQUILATERAL, "Input is equilateral triangle");
    }

    @Test
    public void testIsoscelesTriangle() {
        String result = Triangle.isTriangle("4 6 6");
        Assert.assertEquals(result, Triangle.ISOSCELES, "Input is isosceles triangle");
    }

    public void testNotTriangle() {
        String result = Triangle.isTriangle("4 5 20");
        Assert.assertEquals(result, Triangle.NOT_TRIANGLE, "Input is not triangle");
    }
}
