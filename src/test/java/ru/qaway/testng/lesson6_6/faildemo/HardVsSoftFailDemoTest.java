package ru.qaway.testng.lesson6_6.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import ru.qaway.testng.Triangle;

public class HardVsSoftFailDemoTest {

    // Останавливается на первой ошибке: first expected [triangle] but found [equilateral triangle]
    @Test
    public void hardAsserts() {
        Assert.assertEquals(Triangle.isTriangle("4 4 4"), Triangle.TRIANGLE, "first");
        System.out.println("Дошли до второй проверки");
        Assert.assertEquals(Triangle.isTriangle("4 4 5"), Triangle.TRIANGLE, "second");
    }

    // The following asserts failed: first ..., second ...
    @Test
    public void softAsserts() {
        SoftAssert softly = new SoftAssert();

        softly.assertEquals(Triangle.isTriangle("4 4 4"), Triangle.TRIANGLE, "first");
        System.out.println("Дошли до второй проверки");
        softly.assertEquals(Triangle.isTriangle("4 4 5"), Triangle.TRIANGLE, "second");
        softly.assertEquals(Triangle.isTriangle("4 5 6"), Triangle.TRIANGLE, "third");

        softly.assertAll();
    }
}
