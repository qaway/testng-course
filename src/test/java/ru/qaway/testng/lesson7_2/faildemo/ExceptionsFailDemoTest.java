package ru.qaway.testng.lesson7_2.faildemo;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class ExceptionsFailDemoTest {

    // Expected exception of type class java.io.IOException but got java.lang.ArithmeticException
    @Test(expectedExceptions = IOException.class)
    public void checkNotExpectedException() {
        throw new ArithmeticException();
    }

    // should have thrown an exception of type class java.io.IOException
    @Test(expectedExceptions = IOException.class)
    public void checkNoException() {
        System.out.println("No exception");
    }

    // Expected exception of any of types [...] but got java.lang.ArithmeticException
    @Test(expectedExceptions = {IOException.class, AccessDeniedException.class})
    public void checkNotOneOfExpectedExceptions() {
        throw new ArithmeticException();
    }

    // The exception was thrown with the wrong message: expected "Passed test" but got "Failed test"
    @Test(expectedExceptions = IOException.class, expectedExceptionsMessageRegExp = "Passed test")
    public void checkNotExpectedExceptionMessage() throws IOException {
        throw new IOException("Failed test");
    }

    // Expected Throwable to be thrown, but nothing was thrown
    @Test
    public void assertThrowsNothing() {
        Assert.assertThrows(() -> System.out.println("Failed test"));
    }

    // Expected ArithmeticException to be thrown, but IOException was thrown
    @Test
    public void assertThrowsWrongType() {
        Assert.assertThrows(ArithmeticException.class, () -> { throw new IOException(); });
    }

    // expected [0 - side of the triangle must be positive.] but found [a is not a digit.]
    @Test
    public void expectThrowsWrongMessage() {
        IllegalArgumentException e = Assert.expectThrows(IllegalArgumentException.class,
                () -> Triangle.isTriangle("a 5 6"));

        Assert.assertEquals(e.getMessage(), "0 - side of the triangle must be positive.");
    }
}
