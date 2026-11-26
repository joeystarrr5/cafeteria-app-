import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StaffDashboardFrame extends JFrame {
    private CafeteriaApp app;
    private Staff staff;

    public StaffDashboardFrame(CafeteriaApp app, Staff staff) {
        this.app = app;
        this.staff = staff;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("Staff Dashboard - " + staff.getName());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Orders", createOrdersPanel());
        tabbedPane.addTab("Menu Management", createMenuPanel());
        tabbedPane.addTab("Reports", createReportsPanel());

        add(tabbedPane);
    }

    private JPanel createOrdersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        String[] columns = {"Order ID", "Student ID", "Total", "Status", "Order Time"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        for (StudentOrder order : app.orderManager.getAllOrders()) {
            model.addRow(new Object[]{
                    order.getOrderId(),
                    order.getStudentId(),
                    order.getTotalPrice(),
                    order.getStatus(),
                    order.getOrderTime().toString()
            });
        }

        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton updateStatusBtn = new JButton("Update Status");
        updateStatusBtn.addActionListener(e -> updateOrderStatus(table));

        buttonPanel.add(updateStatusBtn);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void updateOrderStatus(JTable table) {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an order", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String orderId = (String) table.getValueAt(selectedRow, 0);

        Object[] options = {"Preparing", "Ready for Pickup"};
        int choice = JOptionPane.showOptionDialog(this,
                "Select new status for order " + orderId,
                "Update Order Status",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == 0) {
            if (app.orderManager.updateOrderStatus(orderId, "Preparing")) {
                JOptionPane.showMessageDialog(this, "Order status updated to Preparing", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshOrdersTable(table);
            }
        } else if (choice == 1) {
            if (app.orderManager.updateOrderStatus(orderId, "Ready for Pickup")) {
                JOptionPane.showMessageDialog(this, "Order status updated to Ready for Pickup", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshOrdersTable(table);
            }
        }
    }

    private void refreshOrdersTable(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        for (StudentOrder order : app.orderManager.getAllOrders()) {
            model.addRow(new Object[]{
                    order.getOrderId(),
                    order.getStudentId(),
                    order.getTotalPrice(),
                    order.getStatus(),
                    order.getOrderTime().toString()
            });
        }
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

        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton addItemBtn = new JButton("Add Menu Item");
        addItemBtn.addActionListener(e -> addMenuItem());

        buttonPanel.add(addItemBtn);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void addMenuItem() {
        JTextField nameField = new JTextField();
        JTextField descField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField categoryField = new JTextField();
        JTextField pointsField = new JTextField();

        Object[] message = {
                "Name:", nameField,
                "Description:", descField,
                "Price:", priceField,
                "Category:", categoryField,
                "Points:", pointsField
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Menu Item", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                String description = descField.getText();
                double price = Double.parseDouble(priceField.getText());
                String category = categoryField.getText();
                int points = Integer.parseInt(pointsField.getText());

                MenuItem newItem = new MenuItem(name, description, price, category, points);
                app.menuManager.addMenuItem(newItem);

                JOptionPane.showMessageDialog(this, "Menu item added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid price or points value", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private JPanel createReportsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextArea reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setText(app.reportService.generateReport());

        JScrollPane scrollPane = new JScrollPane(reportArea);

        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }
}