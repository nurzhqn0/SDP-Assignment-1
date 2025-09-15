public class Report {
    private final String title;
    private final String author;
    private final String content;
    private final String format;
    private final boolean includeTimestamp;
    private final boolean includePageNumbers;
    private final String headerText;
    private final String footerText;

    private Report(Builder builder) {
        this.title = builder.title;
        this.author = builder.author;
        this.content = builder.content;
        this.format = builder.format;
        this.includeTimestamp = builder.includeTimestamp;
        this.includePageNumbers = builder.includePageNumbers;
        this.headerText = builder.headerText;
        this.footerText = builder.footerText;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getContent() { return content; }
    public String getFormat() { return format; }
    public boolean hasTimestamp() { return includeTimestamp; }
    public boolean hasPageNumbers() { return includePageNumbers; }
    public String getHeaderText() { return headerText; }
    public String getFooterText() { return footerText; }

    @Override
    public String toString() {
        return String.format("Report{title='%s', author='%s', format='%s', " +
                        "timestamp=%s, pageNumbers=%s}",
                title, author, format, includeTimestamp, includePageNumbers);
    }

    public static class Builder {
        private String title;
        private String content;
        private String author = "belgisiz";
        private String format = "PDF";
        private boolean includeTimestamp = false;
        private boolean includePageNumbers = false;
        private String headerText = "";
        private String footerText = "";

        public Builder setTitle(String title) {
            this.title = title;
            return this;
        }

        public Builder setContent(String content) {
            this.content = content;
            return this;
        }

        public Builder setAuthor(String author) {
            this.author = author;
            return this;
        }

        public Builder setFormat(String format) {
            this.format = format;
            return this;
        }

        public Builder includeTimestamp() {
            this.includeTimestamp = true;
            return this;
        }

        public Builder includePageNumbers() {
            this.includePageNumbers = true;
            return this;
        }

        public Builder setHeader(String headerText) {
            this.headerText = headerText;
            return this;
        }

        public Builder setFooter(String footerText) {
            this.footerText = footerText;
            return this;
        }

        public Report build() {
            validateReport();
            return new Report(this);
        }

        private void validateReport() {
            if (isNullOrEmpty(title)) {
                throw new IllegalArgumentException("Report title cannot be null or empty");
            }
            if (isNullOrEmpty(content)) {
                throw new IllegalArgumentException("Report content cannot be null or empty");
            }
            if (format == null) {
                throw new IllegalArgumentException("Report format cannot be null");
            }
        }

        private boolean isNullOrEmpty(String value) {
            return value == null || value.trim().isEmpty();
        }
    }
}