package HomeWork;

public class TestCase {
    private String title;
    private TestStatus status;

    public TestCase(String title, TestStatus status) {
        this.title = title;
        this.status = status;
    }

    public String getTitle() { return title; }
    public TestStatus getStatus() { return status; }

    @Override
    public String toString() {
        return title + " [" + status + "]";
    }
}








