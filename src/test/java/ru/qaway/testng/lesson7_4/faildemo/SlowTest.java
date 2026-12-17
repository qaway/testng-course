package ru.qaway.testng.lesson7_4.faildemo;

import org.testng.annotations.Test;

/**
 * Без timeOut в аннотации, но suite-timeout.xml задаёт time-out="1000" для всех тестов.
 */
public class SlowTest {

    @Test
    public void slowWithoutAttribute() throws InterruptedException {
        Thread.sleep(2000);
    }
}
