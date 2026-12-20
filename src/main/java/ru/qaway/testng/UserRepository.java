package ru.qaway.testng;

import java.util.Map;

/**
 * Учебный справочник пользователей. Данные хранятся в памяти, как будто уже загружены из базы.
 */
public class UserRepository {

    private static final Map<String, User> USERS = Map.of(
            "ivan@example.com", new User("ivan@example.com", "Ivan", "+79990000001"),
            "anna@example.com", new User("anna@example.com", "Anna", null)
    );

    /**
     * Ищет пользователя по email. Если пользователя нет, возвращает null.
     */
    public static User findByEmail(String email) {
        return USERS.get(email);
    }
}
