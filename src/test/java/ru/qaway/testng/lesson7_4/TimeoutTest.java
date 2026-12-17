package ru.qaway.testng.lesson7_4;

import org.testng.annotations.Test;

public class TimeoutTest {

    @Test(timeOut = 1000)
    public void fast() throws InterruptedException {
        Thread.sleep(100);
    }

    // Обычный тест работает в потоке main, тест с timeOut - в TestNG-method=limited-1
    @Test
    public void normal() {
        System.out.println(Thread.currentThread().getName());
    }

    @Test(timeOut = 1000)
    public void limited() {
        System.out.println(Thread.currentThread().getName());
    }
}
