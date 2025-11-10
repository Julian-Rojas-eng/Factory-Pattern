package co.edu.udistrital.factoryPattern.model;

/**
* Specific implementation of a WhatsApp notification.
*/
public class WhatsAppNotification implements Notification {

    /**
    * Sends a simulated notification via WhatsApp.
    */
    @Override
    public void notifyUser() {
        System.out.println("Sending notification via WhatsApp...");
    }
}
