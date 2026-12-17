package ru.qaway.testng.lesson2_2.traps;

import org.testng.annotations.Test;

/**
 * ЛОВУШКА: опечатка в dependsOnMethods. TestNG не запустит НИ ОДНОГО теста:
 * openProfile() depends on nonexistent method logn
 * Запускайте этот класс отдельно, не вместе с остальными.
 */
public class DependsOnTypoTrapTest {

    @Test
    public void login() { System.out.println("login"); }

    @Test(dependsOnMethods = "logn")
    public void openProfile() { System.out.println("openProfile"); }
}
