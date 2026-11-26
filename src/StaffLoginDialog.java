import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StaffLoginDialog extends JDialog {
    private CafeteriaApp app;

    public StaffLoginDialog(JFrame parent, CafeteriaApp app) {
        super(parent, "Staff Login", true);
        this.app = app;
        initializeUI();
    }

    private void initializeUI() {
        setSize(300, 200);
        setLocationRelativeTo(getParent());

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = new JLabel("Staff ID:");
        JTextField idField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(loginBtn);
        panel.add(registerBtn);
        panel.add(cancelBtn);

        loginBtn.addActionListener(e -> {
            String staffId = idField.getText();
            String password = new String(passwordField.getPassword());

            Staff staff = app.staffManager.login(staffId, password);
            if (staff != null) {
                StaffDashboardFrame dashboard = new StaffDashboardFrame(app, staff);
                dashboard.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid staff ID or password!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        registerBtn.addActionListener(e -> {
            StaffRegistrationDialog registration = new StaffRegistrationDialog(this, app);
            registration.setVisible(true);
        });

        cancelBtn.addActionListener(e -> dispose());

        add(panel);
    }
}