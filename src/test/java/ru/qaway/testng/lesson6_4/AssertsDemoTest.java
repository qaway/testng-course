package ru.qaway.testng.lesson6_4;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertsDemoTest {

    @Test(description = "assertSame demo")
    public void testAssertSame() {
        String actual = new String("123");
        String expected = actual;

        Assert.assertSame(actual, expected, "Actual and expected should be the same object");
    }

    @Test(description = "assertNotSame demo")
    public void testAssertNotSame() {
        String actual = new String("123");
        String expected = new String("123");

        Assert.assertNotSame(actual, expected, "Actual and expected should not be the same object");
    }

    @Test(description = "string literals are the same object")
    public void testLiteralsAreSame() {
        String actual = "123";
        String expected = "123";

        Assert.assertSame(actual, expected); // проходит: это один объект из пула строк
    }
}
