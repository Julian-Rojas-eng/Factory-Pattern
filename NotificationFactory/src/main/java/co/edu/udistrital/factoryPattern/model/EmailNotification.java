package co.edu.udistrital.factoryPattern.model;

/**
* Specific implementation of an email notification.
*/
public class EmailNotification implements Notification {

    /**
    * Sends a simulated email notification.
    */
    @Override
    public void notifyUser() {
        System.out.println("Sending email notification...");
    }
}
