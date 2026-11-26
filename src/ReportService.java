public class ReportService implements Reportable {
    private OrderManager orderManager;
    private LoyaltyManager loyaltyManager;

    public ReportService(OrderManager orderManager, LoyaltyManager loyaltyManager) {
        this.orderManager = orderManager;
        this.loyaltyManager = loyaltyManager;
    }

    @Override
    public String generateReport() {
        StringBuilder report = new StringBuilder();
        report.append("=== Daily Report ===\n");
        report.append("Total orders: ").append(orderManager.getTotalOrders()).append("\n");
        report.append("Total revenue: EGP ").append(orderManager.getTotalRevenue()).append("\n");
        report.append("Total points awarded: ").append(loyaltyManager.getTotalPointsAwarded()).append("\n");
        report.append("Total points redeemed: ").append(loyaltyManager.getTotalPointsRedeemed()).append("\n");
        return report.toString();
    }

    public void displayReport() {
        System.out.println(generateReport());
    }
}