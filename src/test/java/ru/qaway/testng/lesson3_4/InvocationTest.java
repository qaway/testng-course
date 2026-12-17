package ru.qaway.testng.lesson3_4;

import org.testng.annotations.Test;

/**
 * Тест выполнится 4 раза в двух потоках: TestNG-methods-1 и TestNG-methods-2.
 */
public class InvocationTest {

    @Test(invocationCount = 4, threadPoolSize = 2)
    public void load() throws InterruptedException {
        System.out.println("load - " + Thread.currentThread().getName());
        Thread.sleep(1000);
    }
}
