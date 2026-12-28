/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 4 - Abstraction (EmailNotification Subclass)
 */

public class EmailNotification extends Notification implements Schedulable{
    private String subject;

    public EmailNotification(String recipient, String message, String subject){
        super(recipient, message);
        this.subject = subject;
    }

    public String getSubject(){
        return subject;
    }

    @Override
    public boolean send(){
        System.out.printf("   [EMAIL SENT] To: %s | Subject: %s | Message: \"%s\"\n", 
                getRecipient(), subject, getMessage());
        return true;
    }

    @Override
    public void schedule(String datetime) {
        System.out.printf("   [EMAIL SCHEDULED] Email to %s scheduled for %s\n", getRecipient(), datetime);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Type: Email | Subject: " + subject;
    }
}
