package ru.qaway.testng.lesson4_4;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderSampleTest {

    @DataProvider(name = "dataProvider")
    public Object[][] dataProviderMethod() {
        return new Object[][] {
                {1, "one"},
                {10, "ten"}
        };
    }

    @Test(dataProvider = "dataProvider")
    public void testSample(Integer digit, String word) {
        System.out.println(digit + " is " + word);
    }
}
