package Days;

import Utils.AdventDay;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class D01Test {

    @Test
    void testFirstTask() {
        final AdventDay day = new D01("day01.txt");

        final var day01 = day.firstTask();

        Assertions.assertEquals(1120, day01);
    }



    @Test
    void testSecondTask() {
        final AdventDay day = new D01("day01.txt");

        final var day01 = day.secondTask();

        assertEquals(6554, day01);
    }


}