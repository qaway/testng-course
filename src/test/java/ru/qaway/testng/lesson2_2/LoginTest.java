package ru.qaway.testng.lesson2_2;

import org.testng.annotations.Test;

/**
 * dependsOnMethods: openDashboardTest после loginTest, logoutTest после openDashboardTest.
 */
public class LoginTest {

    @Test
    public void loginTest() {
        System.out.println("Выполняется авторизация пользователя");
    }

    @Test(dependsOnMethods = "loginTest")
    public void openDashboardTest() {
        System.out.println("Открываем личный кабинет после успешного входа");
    }

    @Test(dependsOnMethods = "openDashboardTest")
    public void logoutTest() {
        System.out.println("Выходим из системы");
    }
}
