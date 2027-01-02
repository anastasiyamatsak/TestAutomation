import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        TestCaseCsvReader reader = new TestCaseCsvReader();
        List<String> files = List.of("test-cases.csv", "test-cases-broken.csv", "missing.csv");

        for (String fileName : files) {
            try {
                List<TestCase> testCases = reader.read(Path.of(fileName));
                System.out.println(fileName + ": прочетени " + testCases.size() + " теста");
                if (fileName.equals("test-cases.csv")) {
                    printStatistics(testCases);
                    writeReport(testCases, Path.of("target", "report.txt"));
                }
            } catch (InvalidTestDataException e) {
                System.out.println("Невалидни данни: " + e.getMessage());
            } catch (NoSuchFileException e) {
                System.out.println("Файлът не е намерен: " + e.getFile());
            } catch (IOException e) {
                System.out.println("Входно-изходна грешка при " + fileName + ": " + e);
            }
        }
    }

    private static void printStatistics(List<TestCase> testCases) {
        System.out.println("FAILED тестове:");
        testCases.stream()
                .filter(t -> t.status() == TestStatus.FAILED)
                .map(TestCase::title)
                .forEach(title -> System.out.println("  " + title));

        testCases.stream()
                .max(Comparator.comparingLong(TestCase::durationMs))
                .ifPresent(t -> System.out.println(
                        "Най-бавен: " + t.title() + " (" + t.durationMs() + " ms)"));

        testCases.stream()
                .mapToLong(TestCase::durationMs)
                .average()
                .ifPresent(avg -> System.out.printf("Средна продължителност: %.1f ms%n", avg));
    }

    private static void writeReport(List<TestCase> testCases, Path report) throws IOException {
        Map<TestStatus, Long> counts = testCases.stream()
                .collect(Collectors.groupingBy(TestCase::status, Collectors.counting()));

        List<String> lines = Arrays.stream(TestStatus.values())
                .map(status -> status + ": " + counts.getOrDefault(status, 0L))
                .toList();

        Files.createDirectories(report.getParent());
        Files.write(report, lines);
    }
}

