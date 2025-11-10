package co.edu.udistrital.factoryPattern.model;

/**
* Specific implementation of an SMS notification.
*/
public class SMSNotification implements Notification {

    /**
    * Sends a simulated notification via text message (SMS).
    */
    @Override
    public void notifyUser() {
        System.out.println("Sending SMS notification......");
    }
}
