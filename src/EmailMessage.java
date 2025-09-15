public class EmailMessage {
    private final String recipient;
    private final String subject;
    private final String body;
    private final String sender;
    private final boolean isHtml;
    private final boolean isUrgent;

    private EmailMessage(Builder builder) {
        this.recipient = builder.recipient;
        this.subject = builder.subject;
        this.body = builder.body;
        this.sender = builder.sender;
        this.isHtml = builder.isHtml;
        this.isUrgent = builder.isUrgent;
    }

    public String getRecipient() { return recipient; }
    public String getSubject() { return subject; }
    public String getBody() { return body; }
    public String getSender() { return sender; }
    public boolean isHtml() { return isHtml; }
    public boolean isUrgent() { return isUrgent; }

    @Override
    public String toString() {
        return String.format("EmailMessage{to='%s', subject='%s', from='%s', html=%s, urgent=%s}",
                recipient, subject, sender, isHtml, isUrgent);
    }

    public static class Builder {
        private String recipient;
        private String subject;
        private String body = "";
        private String sender = "aitu@aitu.com";
        private boolean isHtml = false;
        private boolean isUrgent = false;

        public Builder setRecipient(String recipient) {
            this.recipient = recipient;
            return this;
        }

        public Builder setSubject(String subject) {
            this.subject = subject;
            return this;
        }

        public Builder setBody(String body) {
            this.body = body;
            return this;
        }

        public Builder setSender(String sender) {
            this.sender = sender;
            return this;
        }

        public Builder asHtml() {
            this.isHtml = true;
            return this;
        }

        public Builder markAsUrgent() {
            this.isUrgent = true;
            return this;
        }

        public EmailMessage build() {
            validateEmail();
            return new EmailMessage(this);
        }

        private void validateEmail() {
            if (!isValidEmail(recipient)) {
                throw new IllegalArgumentException("Invalid recipient email address");
            }
            if (isNullOrEmpty(subject)) {
                throw new IllegalArgumentException("Email subject cannot be empty");
            }
            if (sender != null && !isValidEmail(sender)) {
                throw new IllegalArgumentException("Invalid sender email address");
            }
        }

        private boolean isValidEmail(String email) {
            return email != null &&
                    email.trim().contains("@") &&
                    email.trim().contains(".");
        }

        private boolean isNullOrEmpty(String value) {
            return value == null || value.trim().isEmpty();
        }
    }
}