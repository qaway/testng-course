package ru.qaway.testng.lesson4_4.faildemo;

import org.testng.annotations.Test;

/**
 * Провайдер не найден: requires a @DataProvider named : dataProvider
 */
public class DataProviderNotFoundFailDemoTest {

    @Test(dataProvider = "dataProvider")
    public void testSample(Integer digit, String word) {
        System.out.println(digit + " is " + word);
    }
}
