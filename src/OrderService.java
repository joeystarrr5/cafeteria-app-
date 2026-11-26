import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class OrderService {
    private OrderManager orderManager;
    private MenuManager menuManager;
    private LoyaltyManager loyaltyManager;
    private Scanner scanner;

    public OrderService(OrderManager orderManager, MenuManager menuManager, LoyaltyManager loyaltyManager) {
        this.orderManager = orderManager;
        this.menuManager = menuManager;
        this.loyaltyManager = loyaltyManager;
        this.scanner = new Scanner(System.in);
    }

    public StudentOrder placeOrder(Student student) {
        List<OrderItem> items = new ArrayList<>();
        menuManager.displayMenu();

        while (true) {
            System.out.print("Enter item number to add (0 to finish): ");
            int itemNum = getIntInput();
            if (itemNum == 0) break;

            MenuItem item = menuManager.getMenuItem(itemNum - 1);
            if (item != null) {
                System.out.print("Enter quantity: ");
                int quantity = getIntInput();

                items.add(new OrderItem(item, quantity));
                System.out.println("Added: " + item.getName() + " x" + quantity +
                        " - EGP " + (item.getPrice() * quantity) +
                        " (Earns " + (item.getPoints() * quantity) + " points)");
            } else {
                System.out.println("Invalid item number!");
            }
        }

        if (!items.isEmpty()) {
            StudentOrder order = orderManager.createOrder(student.getId(), items);
            int totalPoints = loyaltyManager.calculatePoints(items);
            loyaltyManager.awardPoints(student, totalPoints);
            return order;
        }
        return null;
    }

    private int getIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}