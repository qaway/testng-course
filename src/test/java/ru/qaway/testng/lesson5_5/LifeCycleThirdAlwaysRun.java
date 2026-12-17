package ru.qaway.testng.lesson5_5;

import java.lang.reflect.Method;
import java.util.Arrays;
import org.testng.annotations.*;

/**
 * Исправление ловушки: alwaysRun = true у методов конфигурации без групп.
 */
public class LifeCycleThirdAlwaysRun {

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        System.out.println("BeforeClass");
    }

    @BeforeGroups(groups = {"first-group", "second-group"})
    public void beforeGroups() {
        System.out.println("\tBeforeGroup");
    }

    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {
        System.out.printf("\t\tBeforeMethod : %s.%s\n", getClass().getSimpleName(), method.getName());
    }

    @Test(groups = {"first-group"})
    public void lifeCycleTest1(Method method) {
        printTestInfo(method);
    }

    @Test(groups = {"first-group", "second-group"})
    public void lifeCycleTest2(Method method) {
        printTestInfo(method);
    }

    @Test(groups = {"second-group"})
    public void lifeCycleTest3(Method method) {
        printTestInfo(method);
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(Method method) {
        System.out.printf("\t\tAfterMethod : %s.%s\n", getClass().getSimpleName(), method.getName());
    }

    @AfterGroups(groups = {"first-group", "second-group"})
    public void afterGroups() {
        System.out.println("\tAfterGroup");
    }

    @AfterClass(alwaysRun = true)
    public void afterClass() {
        System.out.println("AfterClass");
    }

    private void printTestInfo(Method method) {
        Arrays.stream(method.getAnnotation(Test.class).groups())
                .map(s -> "\t\t\tGroup name is: " + s)
                .forEach(System.out::println);
        System.out.printf("\t\t\tTest : %s\n", method.getName());
    }
}
