package Days;

import Utils.AdventDay;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class D02Test {

    @Test
    void testFirstTask() {
        final AdventDay day = new D02("day02.txt");

        final var day02 = day.firstTask();

        Assertions.assertEquals(34826702005L, day02);
    }



    @Test
    void testSecondTask() {
        final AdventDay day = new D02("day02.txt");

        final var day02 = day.secondTask();

        assertEquals(6554, day02);
    }


}