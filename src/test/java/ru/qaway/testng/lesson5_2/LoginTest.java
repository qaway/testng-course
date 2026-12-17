package ru.qaway.testng.lesson5_2;

import org.testng.annotations.*;

public class LoginTest {

    @BeforeClass
    public void createUser() { System.out.println("Создаём пользователя"); }

    @BeforeMethod
    public void openBrowser() { System.out.println("Открываем браузер"); }

    @Test
    public void loginWithPassword() { System.out.println("Тест: вход по паролю"); }

    @Test
    public void loginWithEmail() { System.out.println("Тест: вход по email"); }

    @AfterMethod
    public void closeBrowser() { System.out.println("Закрываем браузер"); }

    @AfterClass
    public void deleteUser() { System.out.println("Удаляем пользователя"); }
}
