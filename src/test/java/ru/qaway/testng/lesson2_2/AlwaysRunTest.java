package ru.qaway.testng.lesson2_2;

import org.testng.annotations.Test;

public class AlwaysRunTest {

    @Test
    public void loginTest() {
        System.out.println("loginTest");
    }

    @Test(dependsOnMethods = "loginTest", alwaysRun = true)
    public void cleanUpTest() {
        System.out.println("cleanUpTest выполняется, даже если loginTest упал");
    }
}
