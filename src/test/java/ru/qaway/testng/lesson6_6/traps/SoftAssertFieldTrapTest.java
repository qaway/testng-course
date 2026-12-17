package ru.qaway.testng.lesson6_6.traps;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/**
 * ЛОВУШКА: SoftAssert в поле класса копит ошибки между тестами -
 * b_ok падает с ошибкой из a_fails.
 */
public class SoftAssertFieldTrapTest {

    private final SoftAssert softly = new SoftAssert();  // так делать не надо

    @Test
    public void a_fails() {
        softly.assertEquals(1, 2, "check in a");
        softly.assertAll();
    }

    @Test
    public void b_ok() {
        softly.assertEquals(1, 1, "check in b");
        softly.assertAll();
    }
}
