package ru.qaway.testng.lesson6_3.faildemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertsFailDemoTest {

    // java.lang.AssertionError: Triangle with sides '1 1 1' wasn't initialized expected [null] but found [equilateral triangle]
    @Test(description = "assertNull demo")
    public void testAssertNull() {
        String sides = "1 1 1";
        String actual = Triangle.isTriangle(sides);

        Assert.assertNull(actual,
                String.format("Triangle with sides '%s' wasn't initialized", sides));
    }

    // java.lang.AssertionError: Triangle with sides 'a 4 4' was initialized expected object to not be null
    @Test(description = "assertNotNull demo")
    public void testAssertNotNull() {
        String sides = "a 4 4";
        String actual = null;
        try {
            actual = Triangle.isTriangle(sides);
        } catch (IllegalArgumentException e) {
            // учебный приём
        }

        Assert.assertNotNull(actual,
                String.format("Triangle with sides '%s' was initialized", sides));
    }
}
