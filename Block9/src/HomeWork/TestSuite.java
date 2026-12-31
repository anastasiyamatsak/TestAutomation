package HomeWork;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class TestSuite {

    private final List<TestCase> testCases = new ArrayList<>();

    // 1. add, size, findByTitle
    public void add(TestCase testCase) {
        testCases.add(testCase);
    }

    public int size() {
        return testCases.size();
    }

    public TestCase findByTitle(String title) {
        for (TestCase tc : testCases) {
            if (tc.getTitle().equals(title)) {
                return tc;
            }
        }
        return null;
    }



    public Map<TestStatus, Integer> countByStatus() {
        Map<TestStatus, Integer> counts = new EnumMap<>(TestStatus.class);
        for (TestStatus status : TestStatus.values()) {
            counts.put(status, 0);
        }
        for (TestCase tc : testCases) {
            counts.put(tc.getStatus(), counts.get(tc.getStatus()) + 1);
        }
        return counts;
    }


    public List<String> titlesOf(TestStatus status) {
        List<String> titles = new ArrayList<>();
        for (TestCase tc : testCases) {
            if (tc.getStatus() == status) {
                titles.add(tc.getTitle());
            }
        }
        titles.sort(null);
        return titles;
    }

    public static void main(String[] args) {
        TestSuite suite = new TestSuite();
        suite.add(new TestCase("Button is broken", TestStatus.FAILED));
        suite.add(new TestCase("Login", TestStatus.PASSED));
        suite.add(new TestCase("Algorithm", TestStatus.PASSED));
        suite.add(new TestCase("Search", TestStatus.SKIPPED));

        System.out.println(suite.size());                       // 4
        System.out.println(suite.findByTitle("Login"));         // Login [PASSED]
        System.out.println(suite.findByTitle("Nope"));          // null
        System.out.println(suite.countByStatus());              // {PASSED=2, FAILED=1, SKIPPED=1, BLOCKED=0}
        System.out.println(suite.titlesOf(TestStatus.PASSED));  // [Algorithm, Login]
    }
}










