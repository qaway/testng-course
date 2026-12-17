package ru.qaway.testng.lesson2_2;

import org.testng.annotations.Test;

/**
 * Группы для запуска из Maven:
 * mvn test -Dtest=SmokeGroupsTest -Dgroups=smoke                -> smokeLogin, smokeCart
 * mvn test -Dtest=SmokeGroupsTest -DexcludedGroups=regression   -> smokeLogin, noGroup
 */
public class SmokeGroupsTest {

    @Test(groups = "smoke")
    public void smokeLogin() { System.out.println("smokeLogin"); }

    @Test(groups = {"smoke", "regression"})
    public void smokeCart() { System.out.println("smokeCart"); }

    @Test(groups = "regression")
    public void regressionProfile() { System.out.println("regressionProfile"); }

    @Test
    public void noGroup() { System.out.println("noGroup"); }
}
