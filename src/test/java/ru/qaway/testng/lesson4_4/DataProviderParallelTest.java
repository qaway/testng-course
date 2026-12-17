package ru.qaway.testng.lesson4_4;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * Наборы выполняются параллельно (потоки TestNG-PoolService-N).
 * Число потоков: data-provider-thread-count в src/test/resources/lesson4_4/dp-threads.xml
 */
public class DataProviderParallelTest {

    @DataProvider(parallel = true)
    public Object[][] par() {
        return new Object[][] {{1}, {2}, {3}, {4}};
    }

    @Test(dataProvider = "par")
    public void testPar(Integer i) {
        System.out.println(i + " - " + Thread.currentThread().getName());
    }
}
