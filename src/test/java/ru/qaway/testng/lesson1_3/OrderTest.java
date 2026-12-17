package ru.qaway.testng.lesson1_3;

import org.testng.annotations.Test;

/**
 * Без priority TestNG сортирует тесты по имени как строки (String.compareTo):
 * Beta, alpha, test10, test2, zeta.
 */
public class OrderTest {

    @Test
    public void zeta() { System.out.println("zeta"); }

    @Test
    public void test2() { System.out.println("test2"); }

    @Test
    public void alpha() { System.out.println("alpha"); }

    @Test
    public void Beta() { System.out.println("Beta"); }

    @Test
    public void test10() { System.out.println("test10"); }
}
