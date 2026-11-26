public interface Orderable {
    String getOrderId();
    double getTotalPrice();
    String getStatus();
    void setStatus(String status);
}