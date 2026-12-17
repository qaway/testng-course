package ru.qaway.testng.lesson3_4;

import org.testng.annotations.Test;

public class ParallelSecondTest {

    private void work(String name) throws InterruptedException {
        System.out.println(name + " - " + Thread.currentThread().getName());
        Thread.sleep(1000);
    }

    @Test
    public void testA() throws InterruptedException { work("testA"); }

    @Test
    public void testB() throws InterruptedException { work("testB"); }
}
