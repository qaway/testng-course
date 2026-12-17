package ru.qaway.testng.lesson2_2;

import org.testng.annotations.Test;

/**
 * Зависимость отключена (enabled = false), но благодаря ignoreMissingDependencies
 * TestNG не прерывает запуск, а просто выполняет openProfile().
 */
public class IgnoreMissingDependenciesTest {

    @Test(enabled = false)
    public void login() { System.out.println("login"); }

    @Test(dependsOnMethods = "login", ignoreMissingDependencies = true)
    public void openProfile() { System.out.println("openProfile"); }
}
