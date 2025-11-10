package co.edu.udistrital.factoryPattern.factory;

import co.edu.udistrital.factoryPattern.model.*;

/**
* Factory responsible for creating objects of type {@link Notification}.
* <p>
* Applies the <b>Factory</b> design pattern, which allows creating objects
without exposing the instantiation logic to the client.
* </p>
*/
public class NotificationFactory {

    /**
     * 
    * Creates an instance of {@link Notification} based on the specified type.
    *@param type Type of notification to create ("email", "sms", or "whatsapp").
    *@return An instance of the corresponding notification.
    *@throws IllegalArgumentException If the type is not recognized.
    *
    */
    public static Notification createNotification(String type) {
        if (type == null || type.isEmpty()) {
            throw new IllegalArgumentException("The notification type cannot be null or empty.");
        }

        switch (type.toLowerCase()) {
            case "email":
                return new EmailNotification();
            case "sms":
                return new SMSNotification();
            case "whatsapp":
                return new WhatsAppNotification();
            default:
                throw new IllegalArgumentException("Unknown notification type: " + type);
        }
    }
}
