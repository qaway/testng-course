package ru.qaway.testng.lesson1_3;

import org.testng.annotations.Test;

public class DescriptionTest {

    @Test(description = "Check input is triangle", priority = 1)
    public void testTriangle() {
        System.out.println("testTriangle");
    }
}
