package ru.qaway.testng.lesson6_6;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import ru.qaway.testng.Triangle;

/**
 * Все мягкие проверки проходят - тест зелёный.
 */
public class SoftAssertTest {

    @Test
    public void softAsserts() {
        SoftAssert softly = new SoftAssert();

        softly.assertEquals(Triangle.isTriangle("4 4 4"), Triangle.EQUILATERAL, "first");
        softly.assertEquals(Triangle.isTriangle("4 4 5"), Triangle.ISOSCELES, "second");
        softly.assertEquals(Triangle.isTriangle("4 5 6"), Triangle.TRIANGLE, "third");

        softly.assertAll();
    }
}
