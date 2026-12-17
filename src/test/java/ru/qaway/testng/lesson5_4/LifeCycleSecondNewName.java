package ru.qaway.testng.lesson5_4;

import java.lang.reflect.Method;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

/**
 * Дополнение методом с другим именем: родитель выполняется раньше потомка.
 */
public class LifeCycleSecondNewName extends LifeCycleTestBase {

    @BeforeTest
    public void beforeTest2(XmlTest xmlTest) {
        System.out.printf("\tBeforeTest (from child) : %s <%s>\n", getClass().getSimpleName(), xmlTest.getName());
    }

    @Test
    public void lifeCycleTest1(Method method) {
        System.out.printf("\t\t\t\tTest : %s.%s\n", getClass().getSimpleName(), method.getName());
    }
}
