package observers;

/**
 * Concrete Observer - prints notifications to console.
 */
public class NotificationService implements OrderObserver {

    @Override
    public void update(String message) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📢 NOTIFICATION");
        System.out.println("=".repeat(50));
        System.out.println(message);
        System.out.println("=".repeat(50) + "\n");
    }
}
