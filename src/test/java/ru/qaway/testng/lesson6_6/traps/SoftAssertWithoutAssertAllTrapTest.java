package ru.qaway.testng.lesson6_6.traps;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import ru.qaway.testng.Triangle;

/**
 * ЛОВУШКА: assertAll() забыли - тест PASSED, хотя проверка не прошла.
 */
public class SoftAssertWithoutAssertAllTrapTest {

    @Test
    public void softWithoutAssertAll() {
        SoftAssert softly = new SoftAssert();
        softly.assertEquals(Triangle.isTriangle("4 4 4"), Triangle.TRIANGLE, "first");
    }
}
