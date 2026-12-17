package ru.qaway.testng.lesson6_1;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertsDemoTest {

    @Test(description = "assertEquals demo")
    public void testAssertEquals() {
        String sides = "4 5 6";
        String expected = Triangle.TRIANGLE;

        Assert.assertEquals(Triangle.isTriangle(sides), expected,
                String.format("'%s' are sides of %s", sides, expected));
    }

    @Test(description = "assertNotEquals demo")
    public void testAssertNotEquals() {
        String sides = "4 4 6";
        String expected = Triangle.TRIANGLE;

        Assert.assertNotEquals(Triangle.isTriangle(sides), expected,
                String.format("'%s' aren't sides of %s", sides, expected));
    }
}
