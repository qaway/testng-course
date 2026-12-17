package ru.qaway.testng.lesson2_2;

import org.testng.annotations.Test;

/**
 * dependsOnGroups: addToCartTest после всех тестов группы login.
 */
public class ShopTest {

    @Test(groups = "login")
    public void loginByPassword() {
        System.out.println("Авторизация по логину и паролю");
    }

    @Test(groups = "login")
    public void loginByEmail() {
        System.out.println("Авторизация через email");
    }

    @Test(dependsOnGroups = "login")
    public void addToCartTest() {
        System.out.println("Добавление товара в корзину доступно только авторизованным пользователям");
    }
}
