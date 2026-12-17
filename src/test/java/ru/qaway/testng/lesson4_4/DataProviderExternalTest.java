package ru.qaway.testng.lesson4_4;

import org.testng.annotations.Test;

public class DataProviderExternalTest {

    @Test(dataProvider = "dataProvider", dataProviderClass = DataProviderSample.class)
    public void testSample(Integer digit, String word) {
        System.out.println(digit + " is " + word);
    }
}
