package ru.qaway.testng.lesson7_2;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class ExceptionsExampleTest {

    // ---------- Шаг 1: атрибуты expectedExceptions и expectedExceptionsMessageRegExp ----------

    @Test(expectedExceptions = IOException.class)
    public void checkExpectedException() throws IOException {
        throw new IOException();
    }

    @Test(expectedExceptions = {IOException.class, AccessDeniedException.class})
    public void checkOneOfExpectedExceptions() throws IOException {
        throw new IOException();
    }

    @Test(expectedExceptions = IOException.class, expectedExceptionsMessageRegExp = "Passed test")
    public void checkExpectedExceptionMessage() throws IOException {
        throw new IOException("Passed test");
    }

    @Test(expectedExceptions = IOException.class, expectedExceptionsMessageRegExp = "Passed test.*")
    public void checkExceptionMessageMatched() throws IOException {
        throw new IOException("Passed test - " + System.currentTimeMillis());
    }

    // Подклассы тоже засчитываются: IllegalArgumentException - подкласс RuntimeException
    @Test(expectedExceptions = RuntimeException.class)
    public void subclassAccepted() {
        throw new IllegalArgumentException("sub");
    }

    // ---------- Шаг 2: Assert.assertThrows() и Assert.expectThrows() ----------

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
