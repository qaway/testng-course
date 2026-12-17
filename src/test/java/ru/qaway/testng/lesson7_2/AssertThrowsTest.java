package ru.qaway.testng.lesson7_2;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class AssertThrowsTest {

    @Test
    public void checkThrowedException() {
        Assert.assertThrows(() -> { throw new IOException(); });
    }

    @Test
    public void checkThrowedExpectedException() {
        Assert.assertThrows(IOException.class, () -> { throw new IOException(); });
    }

    @Test
    public void checkZeroSideMessage() {
        IllegalArgumentException e = Assert.expectThrows(IllegalArgumentException.class,
                () -> Triangle.isTriangle("0 5 6"));

        Assert.assertEquals(e.getMessage(), "0 - side of the triangle must be positive.");
    }
}
