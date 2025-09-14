
// Product Class: Report
// According to the Builder Pattern, we have a complex object (Report)
// that should be created step-by-step instead of using a long constructor.

public class Report {
    private final String title;
    private final String author;
    private final String content;
    private final boolean hasSummary;
    private final boolean hasReferences;


    private Report(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.content = builder.content;
        this.hasSummary = builder.hasSummary;
        this.hasReferences = builder.hasReferences;
    }


    @Override
    public String toString() {
        return "Report {" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", content='" + content + '\'' +
                ", summary=" + hasSummary +
                ", references=" + hasReferences +
                '}';
    }

// Nested Builder Class
// Builder Pattern: static inner class to build Report step by step.
// Clean Code:
//  - small functions, each does one thing
//  - meaningful method names (withTitle, includeSummary)
    public static class Builder {
        private String title;
        private String author;
        private String content;
        private boolean hasSummary;
        private boolean hasReferences;

        // Each method name describes exactly what it sets.
        // Returning "this" allows method chaining (fluent interface).
        public Builder withTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder writtenBy(String author) {
            this.author = author;
            return this;
        }

        public Builder withContent(String content) {
            this.content = content;
            return this;
        }

        // Instead of a boolean flag setter (setSummary(true)),
        // we use includeSummary() → Clean Code principle:
        // no confusing flag arguments.
        public Builder includeSummary() {
            this.hasSummary = true;
            return this;
        }

        public Builder includeReferences() {
            this.hasReferences = true;
            return this;
        }

        // Final method: assembles and returns immutable Report.
        public Report build() {
            validate();
            return new Report(this);
        }

        // Validation separated into a dedicated method.
        // Clean Code: small, descriptive, single-purpose function.
        private void validate() {
            if (title == null || title.isBlank()) {
                throw new IllegalArgumentException("Report must have a title.");
            }
            if (author == null || author.isBlank()) {
                throw new IllegalArgumentException("Report must have an author.");
            }
        }
    }
}

