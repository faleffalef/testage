package org.example;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class MainTest {

    // тест для ребенка
    @Test
    public void testChild() {
        int childAge = 10;
        String expectedResult = "ребенок";
        String actualResult = Main.agee(childAge);
        assertEquals(expectedResult, actualResult);
    }

    // тест для взрослого
    @Test
    public void testVzros() {
        int vzrosAge = 30;
        String expectedResult = "взрослый";
        String actualResult = Main.agee(vzrosAge);
        assertEquals(expectedResult, actualResult);
    }

    // тест для пенсионера
    @Test
    public void testDed() {
        int dedAge = 65;
        String expectedResult = "пенсионер";
        String actualResult = Main.agee(dedAge);
        assertEquals(expectedResult, actualResult);
    }

}