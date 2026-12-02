package s05.notifier;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;

class OverdueNotifierTest {

    static class FakeEmailSender implements EmailSender {
        int numberOfEmails = 0;
        String lastRecipient;
        String lastSubject;

        @Override
        public void send(String to, String subject) {
            numberOfEmails++;
            lastRecipient = to;
            lastSubject = subject;
        }
    }

    @Test
    void overdueLoanSendsOneEmail() {
        FakeEmailSender fake = new FakeEmailSender();
        OverdueNotifier notifier = new OverdueNotifier(fake);

        LocalDate today = LocalDate.of(2026, 11, 27);
        OverdueNotifier.Loan loan =
            new OverdueNotifier.Loan(
                "ABC", "Alice", today.minusDays(5)
            );

        notifier.check(loan, today);

        assertEquals(1, fake.numberOfEmails);
        assertEquals("Alice", fake.lastRecipient);
        assertEquals("Overdue: ABC", fake.lastSubject);
    }

    @Test
    void loanDueTodaySendsNoEmail() {
        FakeEmailSender fake = new FakeEmailSender();
        OverdueNotifier notifier = new OverdueNotifier(fake);

        LocalDate today = LocalDate.of(2026, 11, 27);
        OverdueNotifier.Loan loan =
            new OverdueNotifier.Loan(
                "ABC", "Alice", today
            );

        notifier.check(loan, today);

        assertEquals(0, fake.numberOfEmails);
    }
}
