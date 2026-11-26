import java.util.List;

public class LoyaltyManager {
    private int totalPointsAwarded;
    private int totalPointsRedeemed;

    public LoyaltyManager() {
        this.totalPointsAwarded = 0;
        this.totalPointsRedeemed = 0;
    }

    public int calculatePoints(List<OrderItem> items) {
        return items.stream().mapToInt(OrderItem::getPointsEarned).sum();
    }

    public void awardPoints(Student student, int points) {
        student.addLoyaltyPoints(points);
        totalPointsAwarded += points;
        System.out.println("Awarded " + points + " loyalty points!");
    }

    public boolean redeemPoints(Student student, int rewardChoice) {
        if (rewardChoice == 1 && student.deductLoyaltyPoints(100)) {
            totalPointsRedeemed += 100;
            return true;
        } else if (rewardChoice == 2 && student.deductLoyaltyPoints(50)) {
            totalPointsRedeemed += 50;
            return true;
        }
        return false;
    }

    public int getTotalPointsAwarded() {
        return totalPointsAwarded;
    }

    public int getTotalPointsRedeemed() {
        return totalPointsRedeemed;
    }
}