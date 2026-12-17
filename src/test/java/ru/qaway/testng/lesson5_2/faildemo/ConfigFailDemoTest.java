package ru.qaway.testng.lesson5_2.faildemo;

import org.testng.annotations.*;

/**
 * @BeforeMethod падает: все тесты SKIPPED, обычный @AfterMethod пропущен,
 * а @AfterMethod(alwaysRun = true) выполняется.
 */
public class ConfigFailDemoTest {

    @BeforeMethod
    public void openBrowser() {
        throw new RuntimeException("Browser did not start");
    }

    @Test
    public void testA() { }

    @Test
    public void testB() { }

    @Test
    public void testC() { }

    @AfterMethod
    public void closeBrowser() { System.out.println("closeBrowser"); }

    @AfterMethod(alwaysRun = true)
    public void closeBrowserAlways() { System.out.println("closeBrowserAlways"); }
}
