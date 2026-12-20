package ru.qaway.testng.lesson6_3;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.User;
import ru.qaway.testng.UserRepository;

public class AssertsDemoTest {

    @Test(description = "assertNotNull demo")
    public void testAssertNotNull() {
        String email = "ivan@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNotNull(user, String.format("User '%s' not found", email));
    }

    @Test(description = "assertNull demo")
    public void testAssertNull() {
        String email = "nobody@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNull(user, String.format("User '%s' should not exist", email));
    }

    @Test(description = "Optional phone is empty")
    public void testPhoneIsEmpty() {
        String email = "anna@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNotNull(user, String.format("User '%s' not found", email));
        Assert.assertNull(user.getPhone(), "Anna didn't set a phone");
    }

    @Test(description = "Check user before using it")
    public void testUserName() {
        String email = "ivan@example.com";

        User user = UserRepository.findByEmail(email);

        Assert.assertNotNull(user, String.format("User '%s' not found", email));
        Assert.assertEquals(user.getName(), "Ivan");
    }
}
