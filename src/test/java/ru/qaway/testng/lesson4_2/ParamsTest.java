package ru.qaway.testng.lesson4_2;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * Значения приходят из testng.xml (src/test/resources/lesson4_2/params.xml)
 * или из системных свойств: -Dfirst-param-name=... -Dsecond-param-name=...
 */
public class ParamsTest {

    @Test
    @Parameters({"first-param-name", "second-param-name"})
    public void testWithParams(String param, Integer param2) {
        System.out.println(param + " " + param2);
    }
}
