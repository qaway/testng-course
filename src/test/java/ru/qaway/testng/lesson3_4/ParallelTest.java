package ru.qaway.testng.lesson3_4;

import org.testng.annotations.Test;

public class ParallelTest {

    private void work(String name) throws InterruptedException {
        System.out.println(name + " - " + Thread.currentThread().getName());
        Thread.sleep(1000);
    }

    @Test
    public void test1() throws InterruptedException { work("test1"); }

    @Test
    public void test2() throws InterruptedException { work("test2"); }

    @Test
    public void test3() throws InterruptedException { work("test3"); }

    @Test
    public void test4() throws InterruptedException { work("test4"); }
}
