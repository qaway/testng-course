package ru.qaway.testng.lesson6_3;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertsDemoTest {

    @Test(description = "assertNull demo")
    public void testAssertNull() {
        String sides = "a a a";
        String actual = null;
        try {
            actual = Triangle.isTriangle(sides);
        } catch (IllegalArgumentException e) {
            // учебный приём: правильные способы проверки исключений - в разделе 7
        }

        Assert.assertNull(actual,
                String.format("Triangle with sides '%s' wasn't initialized", sides));
    }

    @Test(description = "assertNotNull demo")
    public void testAssertNotNull() {
        String sides = "4 4 4";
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
