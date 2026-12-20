package ru.qaway.testng;

public class User {

    private final String email;
    private final String name;
    private final String phone;

    public User(String email, String name, String phone) {
        this.email = email;
        this.name = name;
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    /**
     * Телефон необязателен: если пользователь его не указал, метод вернёт null.
     */
    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "User{email=" + email + ", name=" + name + ", phone=" + phone + "}";
    }
}
