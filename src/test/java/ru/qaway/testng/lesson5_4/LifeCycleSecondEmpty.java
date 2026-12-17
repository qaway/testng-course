package ru.qaway.testng.lesson5_4;

import java.lang.reflect.Method;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

/**
 * Отключение: переопределение с пустым телом.
 */
public class LifeCycleSecondEmpty extends LifeCycleTestBase {

    @BeforeTest
    public void beforeTest(XmlTest xmlTest) {
    }

    @Test
    public void lifeCycleTest1(Method method) {
        System.out.printf("\t\t\t\tTest : %s.%s\n", getClass().getSimpleName(), method.getName());
    }
}
