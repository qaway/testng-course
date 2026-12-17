package ru.qaway.testng.lesson7_2;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import org.testng.annotations.Test;

public class ExpectedExceptionsTest {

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
}
