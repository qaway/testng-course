package ru.qaway.testng.lesson2_2.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * loginTest падает, поэтому openDashboardTest и logoutTest получают статус SKIPPED.
 */
public class LoginChainFailDemoTest {

    @Test
    public void loginTest() {
        Assert.fail("Login failed");
    }

    @Test(dependsOnMethods = "loginTest")
    public void openDashboardTest() { }

    @Test(dependsOnMethods = "openDashboardTest")
    public void logoutTest() { }
}
