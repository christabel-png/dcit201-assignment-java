/*
 * Name: Chistabel Eyram Kylie Dzokoto
 * Student ID: 22467527
 * Question 4: Abstraction - test program
 */

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0243282586",
                "Your results can be accessed. Log in to the portal to view."));
        service.add(new SmsNotification("0243282587",
                "Dear student, the Faculty of Science wishes to inform all level 200 students that "
                + "registration for this semester closes on Friday at 5pm. Please visit "
                + "academic office if you have not registered yet."));
        service.add(new EmailNotification("kylie.mensah@st.ug.edu.gh",
                "Reminder: DCIT 201 lab session moves to Thursday 10am."));
        service.add(new EmailNotification("kylie.mensah@stug",
                "This address has no dot after the @ so it is invalid."));
        service.add(new PushNotification("tok_9d1e4",
                "Assignment 1 is due tonight at 11:55pm."));
        service.add(new PushNotification("tok_1345",
                "This recipt is too short."));

        System.out.println("Sending all notifications:");
        double totalCost = service.sendAll();
        System.out.println();
        System.out.println("Total cost: GHS " + String.format("%.2f", totalCost));
        System.out.println();

        System.out.println("Scheduling for 2026-12-28 09:00:");
        service.scheduleAll("2026-12-28 09:00");
    }
}
