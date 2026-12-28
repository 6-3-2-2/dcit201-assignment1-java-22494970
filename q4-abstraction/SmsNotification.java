/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 4 - Abstraction (SmsNotification Subclass)
 */

public class SmsNotification extends Notification implements Schedulable{
    private String phoneNumber;

    public SmsNotification(String recipient, String message, String phoneNumber){
        super(recipient, message);
        this.phoneNumber = phoneNumber;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    @Override
    public boolean send(){
        System.out.printf("   [SMS SENT] To: %s (%s) | Message: \"%s\"\n", 
                getRecipient(), phoneNumber, getMessage());
        return true;
    }

    @Override
    public void schedule(String datetime){
        System.out.printf("   [SMS SCHEDULED] SMS to %s (%s) scheduled for %s\n", 
                getRecipient(), phoneNumber, datetime);
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Type: SMS | Phone: " + phoneNumber;
    }
}