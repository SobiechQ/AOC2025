package Days;

import Utils.AdventDay;
import org.jooq.lambda.tuple.Tuple2;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import java.util.function.Supplier;

public class D01 extends AdventDay {

    protected D01(String fileName) {
        super(fileName);
    }

    private Queue<Integer> inputQueue() {
        return this.lines().stream()
                .map(s -> new Tuple2<>(
                        s.substring(0, 1),
                        s.substring(1)
                ))
                .map(t -> t.map1(s -> s.equals("L") ? -1 : 1))
                .map(t -> t.map2(Integer::parseInt))
                .map(t -> t.v1 * t.v2)
                .collect((Supplier<Queue<Integer>>) ArrayDeque::new, Queue::add, Collection::addAll);
    }

    @Override
    public int firstTask() {
        final var queue = inputQueue();
        return step(queue, 0, 50);
    }

    private int step(final Queue<Integer> queue, final int timesZero, final int acc) {
        if (queue.isEmpty())
            return timesZero;
        final var newPos = normalize((queue.poll() + acc) % 100);
        return step(queue, newPos != 0 ? timesZero : timesZero + 1, newPos);
    }

    private int normalize(final int acc) {
        return acc < 0 ? 100 + acc : acc;
    }

    @Override
    public int secondTask() {
        final var queue = inputQueue();
        return step2(queue, 0, 50);
    }

    private int step2(final Queue<Integer> queue, final int timesZero, final int pos) {
        if (queue.isEmpty())
            return timesZero;

        final var nextInstruction = queue.poll();
        final var fullCycles = Math.abs(nextInstruction / 100);
        final var toRotate = nextInstruction % 100;

        final var rotated = pos + toRotate;

        final var passed0 = pos != 0 ? (rotated <= 0 || rotated >= 100 ? 1 : 0) : 0;
        final var newTimesZero = timesZero + fullCycles + passed0;
        final var newPos = normalize2(rotated);

//        System.out.printf("fullCycles [%s], toRotate [%s], rotated [%s], passed0 [%s], newTimes0 [%s], newPos [%s] \n", fullCycles, toRotate, rotated, passed0, newTimesZero, newPos);

        return step2(queue, newTimesZero, newPos);
    }

    private int normalize2(final int acc) {
        return acc < 0 ? 100 + acc : acc >= 100 ? acc - 100 : acc;
    }


}
