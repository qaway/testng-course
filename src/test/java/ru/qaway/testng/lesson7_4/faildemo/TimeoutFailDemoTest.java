package ru.qaway.testng.lesson7_4.faildemo;

import org.testng.annotations.Test;

/**
 * ThreadTimeoutException: Method ...slow() didn't finish within the time-out 1000
 */
public class TimeoutFailDemoTest {

    @Test(timeOut = 1000)
    public void slow() throws InterruptedException {
        Thread.sleep(2000);
    }
}
