package com.froyojo;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void shouldReturnNumbersAdded() {
        int result = Main.add(4,3);
        Assertions.assertEquals(7,result, "3 + 4 should equal 7");
    }
    @Test
    public void shouldReturnNumbersSubtracted() {
        int result = Main.subtract(10,9);
        Assertions.assertEquals(1,result, "10 - 9 should equal 1");
    }
}
