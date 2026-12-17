package ru.qaway.testng.lesson4_4;

import org.testng.annotations.DataProvider;

/**
 * Провайдер данных в отдельном классе. static рекомендуется, но не обязателен.
 */
public class DataProviderSample {

    @DataProvider(name = "dataProvider")
    public static Object[][] dataProviderMethod() {
        return new Object[][] {
                {1, "one"},
                {10, "ten"}
        };
    }
}
