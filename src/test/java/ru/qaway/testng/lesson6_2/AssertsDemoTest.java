package ru.qaway.testng.lesson6_2;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertsDemoTest {

    @Test(description = "assertTrue demo")
    public void testAssertTrue() {
        String sides = "4 4 4";

        Assert.assertTrue(Triangle.isEquilateralTriangle(sides),
                String.format("'%s' are sides of equilateral triangle", sides));
    }

    @Test(description = "assertFalse demo")
    public void testAssertFalse() {
        String sides = "4 4 6";

        Assert.assertFalse(Triangle.isEquilateralTriangle(sides),
                String.format("'%s' aren't sides of equilateral triangle", sides));
    }
}
