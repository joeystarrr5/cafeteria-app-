import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class StudentDashboardFrame extends JFrame {
    private CafeteriaApp app;
    private Student student;
    private JLabel pointsLabel;

    public StudentDashboardFrame(CafeteriaApp app, Student student) {
        this.app = app;
        this.student = student;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Student Dashboard - " + student.getName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Menu", createMenuPanel());
        tabbedPane.addTab("My Orders", createOrdersPanel());
        tabbedPane.addTab("Loyalty Points", createPointsPanel());

        add(tabbedPane);
    }

    private JPanel createMenuPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"Name", "Description", "Price", "Category", "Points"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (MenuItem item : app.menuManager.getAllMenuItems()) {
            model.addRow(new Object[]{
                    item.getName(),
                    item.getDescription(),
                    item.getPrice(),
                    item.getCategory(),
                    item.getPoints()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JButton orderBtn = new JButton("Place Order");
        orderBtn.addActionListener(e -> placeOrder(table));

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(orderBtn, BorderLayout.SOUTH);

        return panel;
    }

    private void placeOrder(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item to order", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String itemName = (String) table.getValueAt(selectedRow, 0);
        MenuItem item = findMenuItemByName(itemName);

        if (item != null) {
            String quantityStr = JOptionPane.showInputDialog(this, "Enter quantity for " + itemName + ":");
            try {
                int quantity = Integer.parseInt(quantityStr);
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this, "Quantity must be positive", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                OrderItem orderItem = new OrderItem(item, quantity);
                List<OrderItem> items = new ArrayList<>();
                items.add(orderItem);

                StudentOrder order = app.orderManager.createOrder(student.getId(), items);
                int points = app.loyaltyManager.calculatePoints(items);
                app.loyaltyManager.awardPoints(student, points);

                JOptionPane.showMessageDialog(this,
                        "Order placed successfully!\nOrder ID: " + order.getOrderId() +
                                "\nTotal: EGP " + order.getTotalPrice() +
                                "\nPoints earned: " + points);

                updatePointsDisplay();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid quantity", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private MenuItem findMenuItemByName(String name) {
        for (MenuItem item : app.menuManager.getAllMenuItems()) {
            if (item.getName().equals(name)) {
                return item;
            }
        }
        return null;
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"Order ID", "Items", "Total", "Status", "Order Time"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (StudentOrder order : app.orderManager.getAllOrders()) {
            if (order.getStudentId().equals(student.getId())) {
                StringBuilder itemsStr = new StringBuilder();
                for (OrderItem item : order.getItems()) {
                    itemsStr.append(item.getMenuItem().getName())
                            .append("(x")
                            .append(item.getQuantity())
                            .append("), ");
                }

                model.addRow(new Object[]{
                        order.getOrderId(),
                        itemsStr.toString(),
                        order.getTotalPrice(),
                        order.getStatus(),
                        order.getOrderTime().toString()
                });
            }
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createPointsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        pointsLabel = new JLabel("Your loyalty points: " + student.getLoyaltyPoints());
        pointsLabel.setFont(new Font("Arial", Font.BOLD, 16));

        JButton redeemBtn = new JButton("Redeem Points");
        redeemBtn.addActionListener(e -> redeemPoints());

        panel.add(pointsLabel, BorderLayout.NORTH);
        panel.add(redeemBtn, BorderLayout.CENTER);

        return panel;
    }

    private void redeemPoints() {
        int points = student.getLoyaltyPoints();

        if (points < 50) {
            JOptionPane.showMessageDialog(this, "You need at least 50 points to redeem rewards", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Object[] options = {"Free Coffee (100 points)", "EGP 10 discount (50 points)"};
        int choice = JOptionPane.showOptionDialog(this,
                "Select a reward to redeem:\nYour points: " + points,
                "Redeem Points",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) {
            if (app.loyaltyManager.redeemPoints(student, 1)) {
                JOptionPane.showMessageDialog(this, "Free coffee reward redeemed!", "Success", JOptionPane.INFORMATION_MESSAGE);
                updatePointsDisplay();
            } else {
                JOptionPane.showMessageDialog(this, "Not enough points for this reward", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (choice == 1) {
            if (app.loyaltyManager.redeemPoints(student, 2)) {
                JOptionPane.showMessageDialog(this, "EGP 10 discount reward redeemed!", "Success", JOptionPane.INFORMATION_MESSAGE);
                updatePointsDisplay();
            } else {
                JOptionPane.showMessageDialog(this, "Not enough points for this reward", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void updatePointsDisplay() {
        if (pointsLabel != null) {
            pointsLabel.setText("Your loyalty points: " + student.getLoyaltyPoints());
        }
    }
}