package ru.qaway.testng.lesson6_5.faildemo;

import java.util.List;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CollectionsAndNumbersFailDemoTest {

    // java.lang.AssertionError: Lists differ at element [0]: c != a expected [c] but found [a]
    @Test
    public void listOrderMatters() {
        Assert.assertEquals(List.of("a", "b", "c"), List.of("c", "b", "a"));
    }

    // java.lang.AssertionError: expected [0.3] but found [0.30000000000000004]
    @Test
    public void doubleExact() {
        Assert.assertEquals(0.1 + 0.2, 0.3);
    }

    // java.lang.AssertionError: Not implemented yet
    @Test
    public void newFeature() {
        Assert.fail("Not implemented yet");
    }
}
