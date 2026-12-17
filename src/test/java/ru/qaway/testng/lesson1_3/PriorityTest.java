package ru.qaway.testng.lesson1_3;

import org.testng.annotations.Test;

/**
 * Чем меньше priority, тем раньше тест. По умолчанию priority = 0.
 * Порядок: lowest (-1), noPriority (0), first (1), second (2).
 */
public class PriorityTest {

    @Test(priority = 2)
    public void second() { System.out.println("second, priority = 2"); }

    @Test(priority = 1)
    public void first() { System.out.println("first, priority = 1"); }

    @Test
    public void noPriority() { System.out.println("noPriority, priority = 0"); }

    @Test(priority = -1)
    public void lowest() { System.out.println("lowest, priority = -1"); }
}
