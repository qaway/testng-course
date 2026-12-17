package ru.qaway.testng.lesson4_4.faildemo;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * В наборе три значения, а у метода два аргумента: Data provider mismatch.
 */
public class DataProviderMismatchFailDemoTest {

    @DataProvider(name = "dataProvider")
    public Object[][] dataProviderMethod() {
        return new Object[][] {
                {1, "one", "I"},
                {10, "ten", "X"}
        };
    }

    @Test(dataProvider = "dataProvider")
    public void testSample(Integer digit, String word) {
        System.out.println(digit + " is " + word);
    }
}
