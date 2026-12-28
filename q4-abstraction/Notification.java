/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 4 - Abstraction (Abstract Base Class)
 */

public abstract class Notification{
    private String recipient;
    private String message;

    public Notification(String recipient, String message){
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient(){
        return recipient;
    }

    public String getMessage(){
        return message;
    }

    public abstract boolean send();

    public String getDetails(){
        return String.format("Recipient: %s | Message: \"%s\"", recipient, message);
    }
}