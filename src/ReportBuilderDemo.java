public class ReportBuilderDemo {

    public static void main(String[] args) {
        demonstrateDirectBuilding();
        demonstrateDirectorUsage();
        demonstrateEmailBuilding();
        demonstrateErrorHandling();
    }

    private static void demonstrateDirectBuilding() {
        printSectionHeader("Direct Builder Usage");

        Report simpleReport = new Report.Builder()
                .setTitle("Monthly Sales")
                .setContent("Sales data for March")
                .build();

        Report complexReport = new Report.Builder()
                .setTitle("Quarterly Analysis")
                .setContent("Detailed quarterly report content")
                .setAuthor("John Smith")
                .setFormat("PDF")
                .includeTimestamp()
                .includePageNumbers()
                .setHeader("Q1 2024 Analysis")
                .setFooter("Confidential Document")
                .build();

        printReport(simpleReport);
        printReport(complexReport);
    }

    private static void demonstrateDirectorUsage() {
        printSectionHeader("Director Pattern Usage");

        ReportDirector director = new ReportDirector();

        Report simpleReport = director.createSimpleReport(
                "System Status", "All systems operational");

        Report detailedReport = director.createDetailedReport(
                "Annual Review", "Complete annual performance review", "Jane Doe");

        Report presentationReport = director.createPresentationReport(
                "Board Meeting", "Quarterly board presentation", "CEO");

        Report technicalReport = director.createTechnicalReport(
                "API Documentation", "REST API usage guidelines", "Tech Team");

        printReport(simpleReport);
        printReport(detailedReport);
        printReport(presentationReport);
        printReport(technicalReport);
    }

    private static void demonstrateEmailBuilding() {
        printSectionHeader("EmailMessage Builder Usage");

        EmailMessage basicEmail = new EmailMessage.Builder()
                .setRecipient("aitu@aitu.com")
                .setSubject("Welcome")
                .setBody("Welcome to our service!")
                .build();

        EmailMessage htmlEmail = new EmailMessage.Builder()
                .setRecipient("manager@company.com")
                .setSubject("Urgent: Server Issue")
                .setBody("<h1>Server Alert</h1><p>Immediate attention required</p>")
                .setSender("alerts@company.com")
                .asHtml()
                .markAsUrgent()
                .build();

        printEmail(basicEmail);
        printEmail(htmlEmail);
    }

    private static void demonstrateErrorHandling() {
        printSectionHeader("Error Handling Demonstration");

        try {
            new Report.Builder()
                    .setTitle("")
                    .setContent("Some content")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            new EmailMessage.Builder()
                    .setRecipient("invalid-email")
                    .setSubject("Test")
                    .build();
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }

    private static void printSectionHeader(String title) {
        System.out.println("\n=== " + title + " ===");
    }

    private static void printReport(Report report) {
        System.out.println(report.toString());
        printOptionalField("Header", report.getHeaderText());
        printOptionalField("Footer", report.getFooterText());
        System.out.println();
    }

    private static void printEmail(EmailMessage email) {
        System.out.println(email.toString());
        if (!email.getBody().isEmpty()) {
            System.out.println("  Body: " +
                    (email.getBody().length() > 50 ?
                            email.getBody().substring(0, 50) + "..." :
                            email.getBody()));
        }
        System.out.println();
    }

    private static void printOptionalField(String fieldName, String value) {
        if (value != null && !value.isEmpty()) {
            System.out.println("  " + fieldName + ": " + value);
        }
    }
}