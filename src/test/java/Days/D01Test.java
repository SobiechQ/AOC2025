package Days;

import Utils.AdventDay;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class D01Test {
    @Test
    void testFirstTaskExample() {
        final AdventDay day = new D01("day01Example.txt");

        final var day01 = day.firstTask();

        Assertions.assertEquals(3, day01);
    }

    @Test
    void testFirstTask() {
        final AdventDay day = new D01("day01.txt");

        final var day01 = day.firstTask();

        Assertions.assertEquals(1120, day01);
    }

    @Test
    void testSecondTaskExample() {
        final AdventDay day = new D01("day01Example.txt");

        final var day01 = day.secondTask();
        System.out.println(day01);

        Assertions.assertEquals(6, day01);
    }

    @Test
    void testSecondTask() {
        final AdventDay day = new D01("day01.txt");

        final var day01 = day.secondTask();
        System.out.println(day01);

        Assertions.assertTrue(day01 > 4367);
    }


}