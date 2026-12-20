package ru.qaway.testng.lesson6_3.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.User;
import ru.qaway.testng.UserRepository;

public class AssertsFailDemoTest {

    // java.lang.AssertionError: User 'ivan@example.com' should not exist expected [null] but found [User{email=ivan@example.com, name=Ivan, phone=+79990000001}]
    @Test(description = "assertNull fails: user exists")
    public void testAssertNull() {
        String email = "ivan@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNull(user, String.format("User '%s' should not exist", email));
    }

    // java.lang.AssertionError: User 'petr@example.com' not found expected object to not be null
    @Test(description = "assertNotNull fails: user not found")
    public void testAssertNotNull() {
        String email = "petr@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNotNull(user, String.format("User '%s' not found", email));
    }

    // java.lang.NullPointerException: Cannot invoke "ru.qaway.testng.User.getName()" because "user" is null
    @Test(description = "No check before using the user")
    public void testUserNameWithoutCheck() {
        String email = "petr@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertEquals(user.getName(), "Petr");
    }

    // java.lang.AssertionError: User 'petr@example.com' not found expected object to not be null
    @Test(description = "assertNotNull before using the user")
    public void testUserNameWithCheck() {
        String email = "petr@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNotNull(user, String.format("User '%s' not found", email));
        Assert.assertEquals(user.getName(), "Petr");
    }
}
