package ru.qaway.testng.lesson5_2;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

/**
 * ITestResult в @AfterMethod: можно узнать, прошёл ли тест.
 */
public class TestResultTest {

    @Test
    public void passingTest() { }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result) {
        if (!result.isSuccess()) {
            System.out.println("Тест упал: " + result.getName());
        } else {
            System.out.println("Тест прошёл: " + result.getName());
        }
    }
}
