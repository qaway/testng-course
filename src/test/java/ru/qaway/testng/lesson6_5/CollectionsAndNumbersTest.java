package ru.qaway.testng.lesson6_5;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CollectionsAndNumbersTest {

    @Test
    public void listSameOrder() {
        Assert.assertEquals(List.of("chrome", "firefox", "edge"), List.of("chrome", "firefox", "edge"));
    }

    @Test
    public void listNoOrder() {
        Assert.assertEqualsNoOrder(List.of("a", "b", "c"), List.of("c", "b", "a"));
    }

    @Test
    public void arrayNoOrder() {
        Assert.assertEqualsNoOrder(new Object[]{"a", "b", "c"}, new Object[]{"c", "b", "a"});
    }

    @Test
    public void doubleWithDelta() {
        Assert.assertEquals(0.1 + 0.2, 0.3, 0.0001);
    }
}
