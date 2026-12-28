/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 4 - Abstraction (AppPushNotification Subclass)
 */

public class AppPushNotification extends Notification{
    private String deviceToken;

    public AppPushNotification(String recipient, String message, String deviceToken){
        super(recipient, message);
        this.deviceToken = deviceToken;
    }

    public String getDeviceToken(){
        return deviceToken;
    }

    @Override
    public boolean send(){
        System.out.printf("   [PUSH NOTIFICATION SENT] To: %s | Token: %s | Message: \"%s\"\n", 
                getRecipient(), deviceToken, getMessage());
        return true;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + " | Type: App Push | Token: " + deviceToken;
    }
}