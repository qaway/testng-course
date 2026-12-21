package ru.qaway.testng.lesson4_3;

import org.testng.annotations.*;

/**
 * С @Optional класс можно запускать и без testng.xml: подставятся safari и 10.
 */
public class ParametersOptionalTest {

    @BeforeClass
    @Parameters({"browser", "users"})
    public void beforeClass(@Optional("safari") String browser, @Optional("10") Integer users) {
        System.out.printf("Next tests will run with params (browser=%s, users=%s)%n%n", browser, users);
    }

    @Test
    @Parameters("browser")
    public void testLogin(@Optional("safari") String browser) {
        System.out.printf("Check login with browser=%s%n", browser);
    }

    @Test
    @Parameters({"browser", "users"})
    public void testConcurrentLogin(@Optional("safari") String browser, @Optional("10") Integer users) {
        System.out.printf("Check concurrent login with params(browser=%s, users=%s)%n", browser, users);
    }

    @AfterClass
    @Parameters({"browser", "users"})
    public void afterClass(@Optional("safari") String browser, @Optional("10") Integer users) {
        System.out.printf("%nPrevious tests have run with params(browser=%s, users=%s)%n%n", browser, users);
    }
}
