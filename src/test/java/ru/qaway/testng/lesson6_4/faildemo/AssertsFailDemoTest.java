package ru.qaway.testng.lesson6_4.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertsFailDemoTest {

    // java.lang.AssertionError: Actual and expected should be the same object expected [123] but found [123]
    @Test(description = "assertSame demo")
    public void testAssertSame() {
        String actual = new String("123");
        String expected = new String("123");

        Assert.assertSame(actual, expected, "Actual and expected should be the same object");
    }

    // java.lang.AssertionError: expected not same [123] but found [123]
    @Test(description = "assertNotSame demo")
    public void testAssertNotSame() {
        String actual = new String("123");
        String expected = actual;

        Assert.assertNotSame(actual, expected);
    }
}
