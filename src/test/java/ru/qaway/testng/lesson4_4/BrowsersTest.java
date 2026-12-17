package ru.qaway.testng.lesson4_4;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Object[] - для теста с одним аргументом: 3 запуска.
 */
public class BrowsersTest {

    @DataProvider
    public Object[] browsers() {
        return new Object[] {"chrome", "firefox", "edge"};
    }

    @Test(dataProvider = "browsers")
    public void testLogin(String browser) {
        System.out.println("login in " + browser);
    }
}
