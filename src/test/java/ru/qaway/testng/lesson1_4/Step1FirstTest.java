package ru.qaway.testng.lesson1_4;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

/**
 * Шаг 1: первый тест.
 */
public class Step1FirstTest {

    @Test
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE, "Input is triangle");
    }
}
