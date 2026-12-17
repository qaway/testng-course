package ru.qaway.testng.lesson3_3;

import org.testng.annotations.Test;

public class GroupsTest {

    @Test(groups = "smoke")
    public void smokeLogin() { System.out.println("smokeLogin"); }

    @Test(groups = {"smoke", "regression"})
    public void smokeCart() { System.out.println("smokeCart"); }

    @Test(groups = "regression")
    public void regressionProfile() { System.out.println("regressionProfile"); }

    @Test(groups = {"regression", "slow"})
    public void regressionReport() { System.out.println("regressionReport"); }

    @Test
    public void noGroup() { System.out.println("noGroup"); }
}
