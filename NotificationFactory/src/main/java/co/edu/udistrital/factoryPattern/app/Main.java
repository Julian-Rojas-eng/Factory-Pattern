package co.edu.udistrital.factoryPattern.app;

import co.edu.udistrital.factoryPattern.factory.NotificationFactory;
import co.edu.udistrital.factoryPattern.model.Notification;

/**
* Main class demonstrating the use of the Factory pattern
* for creating different types of notifications.
*/
public class Main {

    /**
    * Main method of the program.
    * Creates different types of notifications using the factory.
    *@param args Command-line arguments (not used).
    */
    public static void main(String[] args) {
        Notification email = NotificationFactory.createNotification("email");
        email.notifyUser();

        Notification sms = NotificationFactory.createNotification("sms");
        sms.notifyUser();

        Notification whatsapp = NotificationFactory.createNotification("whatsapp");
        whatsapp.notifyUser();
    }
}
