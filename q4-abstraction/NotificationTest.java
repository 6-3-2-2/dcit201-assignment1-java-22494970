/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 4 - Abstraction (Test Suite)
 */

public class NotificationTest {
    public static void main(String[] args) {
        System.out.println("=== QUESTION 4: STUDENT NOTIFICATION ABSTRACTION TEST ===\n");

        Notification[] notifications = new Notification[3];
        notifications[0] = new EmailNotification("michelle@st.ug.edu.gh", "DCIT 201 Assignment 1 is due next week.", "Assignment Reminder");
        notifications[1] = new SmsNotification("Kofi Mensah", "Your library book is overdue.", "0240001122");
        notifications[2] = new AppPushNotification("Ama Osei", "New grade posted for DCIT 201.", "TOK-99887766");

        System.out.println("--- 1. Broadcasting Notifications ---");
        for (Notification n : notifications) {
            System.out.println(n.getDetails());
            n.send();
            System.out.println();
        }

        System.out.println("--- 2. Scheduling Schedulable Notifications ---");
        String scheduledTime = "2027-01-15 09:00 AM";
        for (Notification n : notifications) {
            if (n instanceof Schedulable) {
                Schedulable s = (Schedulable) n;
                s.schedule(scheduledTime);
            } else {
                System.out.printf("   [NOT SCHEDULABLE] %s notification for %s does not support scheduling.\n", 
                        n.getClass().getSimpleName(), n.getRecipient());
            }
        }
    }
}