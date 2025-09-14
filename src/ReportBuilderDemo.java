
// Client Code (Demo)
// Separate class demonstrating Builder Pattern.
// Clean Code: main() does one thing only → creates and prints a Report.

public class ReportBuilderDemo {
    public static void main(String[] args) {
        Report report = new Report.Builder()
                .withTitle("Design Patterns in Java")
                .writtenBy("Farida Dovletbayeva")
                .withContent("This report explains the Builder Pattern with Clean Code principles...")
                .includeSummary()
                .includeReferences()
                .build();

        System.out.println(report);
    }
}