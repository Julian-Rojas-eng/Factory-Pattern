package co.edu.udistrital.factoryPattern.model;

/**

* Interface that defines the contract for notifications.
* Each notification type must implement the {@code notifyUser()} method.
*/
public interface Notification {

    /**
    * Sends a notification to the user.
    * The specific implementation depends on the type of notification.
    */
    void notifyUser();
}