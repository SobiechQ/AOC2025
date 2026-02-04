package Days;

import Utils.AdventDay;
import com.sun.jdi.connect.Connector;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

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

        assertEquals(43287141963L, day02);
    }
}