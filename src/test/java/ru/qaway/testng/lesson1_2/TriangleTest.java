package ru.qaway.testng.lesson1_2;

import org.testng.Assert;
import org.testng.annotations.Test;
import ru.qaway.testng.Triangle;

public class TriangleTest {

    @Test
    public void testTriangle() {
        String result = Triangle.isTriangle("4 5 6");
        Assert.assertEquals(result, Triangle.TRIANGLE);
    }
}
