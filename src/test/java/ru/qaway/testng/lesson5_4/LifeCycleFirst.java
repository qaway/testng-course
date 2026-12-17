package ru.qaway.testng.lesson5_4;

import java.lang.reflect.Method;
import org.testng.annotations.Test;

public class LifeCycleFirst extends LifeCycleTestBase {

    @Test
    public void lifeCycleTest1(Method method) {
        System.out.printf("\t\t\t\tTest : %s.%s\n", getClass().getSimpleName(), method.getName());
    }

    @Test
    public void lifeCycleTest2(Method method) {
        System.out.printf("\t\t\t\tTest : %s.%s\n", getClass().getSimpleName(), method.getName());
    }
}
