package ru.qaway.testng.lesson5_2;

import org.testng.annotations.*;

/**
 * Запустите src/test/resources/lesson5_2/twice.xml:
 * BeforeSuite - 1, BeforeTest - 2, BeforeClass - 2, BeforeMethod - 6.
 */
public class CountTest {

    @BeforeSuite
    public void beforeSuite() { System.out.println("BeforeSuite"); }

    @BeforeTest
    public void beforeTest() { System.out.println("BeforeTest"); }

    @BeforeClass
    public void beforeClass() { System.out.println("BeforeClass"); }

    @BeforeMethod
    public void beforeMethod() { System.out.println("BeforeMethod"); }

    @Test
    public void a() { }

    @Test
    public void b() { }

    @Test
    public void c() { }
}
