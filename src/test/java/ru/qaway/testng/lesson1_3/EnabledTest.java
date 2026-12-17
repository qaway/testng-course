package ru.qaway.testng.lesson1_3;

import org.testng.annotations.Test;

public class EnabledTest {

    // Отключён до исправления бага BUG-123: неверный тип треугольника для сторон 4 6 6
    @Test(enabled = false)
    public void testIsoscelesTriangle() {
        System.out.println("testIsoscelesTriangle");
    }

    @Test
    public void testNotTriangle() {
        System.out.println("testNotTriangle");
    }
}
