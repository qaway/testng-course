package ru.qaway.testng.lesson1_3;

import org.testng.annotations.Test;

/**
 * @Test над классом: тестами становятся все public-методы класса.
 */
@Test
public class ClassLevelAnnotationTest {

    public void testTriangle() {
        System.out.println("testTriangle");
    }

    public void testNotTriangle() {
        System.out.println("testNotTriangle");
    }
}
