package s05.notifier;

import java.time.LocalDate;

/** Section 5: the class from the test doubles question. */

interface EmailSender {
    void send(String to, String subject);
}

public class OverdueNotifier {
    public record Loan(String title, String borrower, LocalDate due) {}

    private final EmailSender mailer;
    public OverdueNotifier(EmailSender mailer) {
        this.mailer = mailer;
    }


    // Emails the borrower if the loan is overdue on the given day
    public void check(Loan loan, LocalDate today) {
        if (today.isAfter(loan.due())) {
            mailer.send(loan.borrower(), "Overdue: " + loan.title());
        }
    }
}

// Stands in for a class that really connects to a mail server
class SmtpMailer implements EmailSender {
    private final String host;
    SmtpMailer(String host) { this.host = host; }
    @Override 
    public void send(String to, String subject) {
        throw new IllegalStateException("no mail server at " + host);
    }
}
