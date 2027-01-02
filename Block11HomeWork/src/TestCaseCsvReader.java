import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TestCaseCsvReader {

    private static final int COLUMN_COUNT = 4; // id,name,status,durationMs

    public List<TestCase> read(Path file) throws IOException, InvalidTestDataException {
        List<TestCase> testCases = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            reader.readLine(); // заглавен ред
            int lineNumber = 1;
            String line;

            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (!line.isBlank()) {
                    testCases.add(parse(line, file, lineNumber));
                }
            }
        }
        return testCases;
    }

    private TestCase parse(String line, Path file, int lineNumber) throws InvalidTestDataException {
        String location = file.getFileName() + ", ред " + lineNumber + ": ";
        String[] columns = line.split(",", -1); // -1 запазва празните колони в края

        if (columns.length != COLUMN_COUNT) {
            throw new InvalidTestDataException(location + "грешен брой колони (очаквани "
                    + COLUMN_COUNT + ", намерени " + columns.length + ")");
        }

        TestStatus status;
        try {
            status = TestStatus.valueOf(columns[2].trim());
        } catch (IllegalArgumentException e) {
            throw new InvalidTestDataException(
                    location + "непознат статус '" + columns[2].trim() + "'", e);
        }

        long durationMs;
        try {
            durationMs = Long.parseLong(columns[3].trim());
        } catch (NumberFormatException e) {
            throw new InvalidTestDataException(
                    location + "очаквано число, намерено '" + columns[3].trim() + "'", e);
        }

        return new TestCase(columns[0].trim(), columns[1].trim(), status, durationMs);
    }
}
