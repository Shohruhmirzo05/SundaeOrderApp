package observers;

/**
 * Subject interface - part of Observer pattern (Behavioral).
 */
public interface OrderSubject {
    void attach(OrderObserver observer);

    void detach(OrderObserver observer);

    void notifyObservers(String message);
}
