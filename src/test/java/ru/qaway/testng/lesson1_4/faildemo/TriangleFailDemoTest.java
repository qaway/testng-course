package ru.qaway.testng.lesson1_4.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Демонстрация падения: стороны 4 4 6 - равнобедренный треугольник, а ждём обычный.
 * java.lang.AssertionError: Input is triangle expected [triangle] but found [isosceles triangle]
 */
public class TriangleFailDemoTest {

    @Test(description = "Check input is triangle")
    public void testTriangle() {
        String result = Triangle.isTriangle("4 4 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }
}
