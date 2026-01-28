package Utils;

import lombok.Getter;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.util.stream.Stream;

@Getter
public abstract class AdventDay {
    private final String fileName;

    protected AdventDay(String fileName) {
        this.fileName = fileName;
    }

    public abstract int firstTask();

    public abstract int secondTask();

    public List<String> lines() {
        try (final var reader = new BufferedReader(new FileReader("src/main/resources/" + this.getFileName()))) {
            return reader.lines().toList();
        } catch (Exception _) {
            return List.of();
        }
    }
}