package Days;

import Utils.AdventDay;
import org.jooq.lambda.Seq;
import org.jooq.lambda.tuple.Tuple2;

import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;

public class D02 extends AdventDay {

    @Override
    public Stream<String> lines() {
        return super.lines()
                .flatMap(s -> Stream.of(s.split(",")));
    }

    private Stream<Tuple2<Long, Long>> ranges() {
        return this.lines()
                .map(s -> s.split("-"))
                .map(a -> new Tuple2<>(a[0], a[1]))
                .map(t -> t.map1(Long::parseLong))
                .map(t -> t.map2(Long::parseLong));
    }

    protected D02(String fileName) {
        super(fileName);
    }

    @Override
    public long firstTask() {
        return this.ranges()
                .mapToLong(t -> this.sumInvalid(t.v1, t.v2))
                .sum();
    }

    private long sumInvalid(long from, long to) {
        return LongStream.range(from, to + 1)
                .filter(this::isInvalid)
                .sum();
    }

    private boolean isInvalid(long id) {
        final var length = this.length(id);
        if (length % 2 == 1)
            return false;
        final var pow = Math.pow(10, (double) length / 2);
        return ((int) (id / pow)) == ((int) (id % pow));
    }

    private long length(long id) {
        return (long) (Math.floor(Math.log10(id)) + 1);
    }

    @Override
    public long secondTask() {
        return this.ranges()
                .mapToLong(t -> this.sumInvalid2(t.v1, t.v2))
                .sum();
    }

    private long sumInvalid2(long from, long to) {
        return LongStream.range(from, to + 1)
                .filter(this::isInvalid2String)
                .sum();
    }

    private boolean isInvalid2String(long id) {
        final var input = new StringBuilder().append(id);
        var halfLength = input.length() / 2;

        final var word = new StringBuilder(input);

        while (halfLength != 0) {
            final var first = word.charAt(0);
            word.deleteCharAt(0);
            word.append(first);

            if (word.compareTo(input) == 0) {
                System.out.println(id);
                return true;
            }

            halfLength--;
        }

        return false;
    }

}
