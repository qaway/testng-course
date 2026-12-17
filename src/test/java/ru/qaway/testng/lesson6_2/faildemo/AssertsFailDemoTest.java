package ru.qaway.testng.lesson6_2.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertsFailDemoTest {

    // java.lang.AssertionError: '4 4 5' are sides of equilateral triangle expected [true] but found [false]
    @Test(description = "assertTrue demo")
    public void testAssertTrue() {
        String sides = "4 4 5";

        Assert.assertTrue(Triangle.isEquilateralTriangle(sides),
                String.format("'%s' are sides of equilateral triangle", sides));
    }

    // Плохая практика: сравнение через assertTrue даёт только expected [true] but found [false]
    @Test(description = "assertTrue demo wrong")
    public void testAssertTrueWrong() {
        String sides = "4 4 5";
        String expected = Triangle.TRIANGLE;

        Assert.assertTrue(Triangle.isTriangle(sides).equals(expected));
    }

    // Лучше: expected [triangle] but found [isosceles triangle]
    @Test(description = "assertEquals instead of assertTrue")
    public void testAssertEqualsBetter() {
        String sides = "4 4 5";
        String expected = Triangle.TRIANGLE;

        Assert.assertEquals(Triangle.isTriangle(sides), expected);
    }
}
