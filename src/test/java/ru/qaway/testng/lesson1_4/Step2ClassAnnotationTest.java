package ru.qaway.testng.lesson1_4;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 2: четыре теста, @Test стоит над классом. Запустится 4 теста.
 */
@Test
public class Step2ClassAnnotationTest {

    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }

    public void testEquilateralTriangle() {
        String result = Triangle.isTriangle("4 4 4");
        Assert.assertEquals(result, Triangle.EQUILATERAL, "Input is equilateral triangle");
    }

    public void testIsoscelesTriangle() {
        String result = Triangle.isTriangle("4 6 6");
        Assert.assertEquals(result, Triangle.ISOSCELES, "Input is isosceles triangle");
    }

    public void testNotTriangle() {
        String result = Triangle.isTriangle("4 5 20");
        Assert.assertEquals(result, Triangle.NOT_TRIANGLE, "Input is not triangle");
    }
}
