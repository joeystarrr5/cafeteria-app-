import java.time.LocalDateTime;
import java.util.List;

public class StudentOrder implements Orderable {
    private String orderId;
    private String studentId;
    private List<OrderItem> items;
    private double totalPrice;
    private String status;
    private LocalDateTime orderTime;

    public StudentOrder(String orderId, String studentId, List<OrderItem> items) {
        this.orderId = orderId;
        this.studentId = studentId;
        this.items = items;
        this.totalPrice = calculateTotal();
        this.status = "Pending";
        this.orderTime = LocalDateTime.now();
    }

    private double calculateTotal() {
        return items.stream().mapToDouble(OrderItem::getItemTotal).sum();
    }

    public String getOrderId() { return orderId; }
    public String getStudentId() { return studentId; }
    public List<OrderItem> getItems() { return items; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public LocalDateTime getOrderTime() { return orderTime; }

    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "Order ID: " + orderId + ", Student: " + studentId +
                ", Total: EGP " + totalPrice + ", Status: " + status;
    }
}