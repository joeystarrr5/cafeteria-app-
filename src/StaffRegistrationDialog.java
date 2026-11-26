import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StaffRegistrationDialog extends JDialog {
    private CafeteriaApp app;

    public StaffRegistrationDialog(JDialog parent, CafeteriaApp app) {
        super(parent, "Staff Registration", true);
        this.app = app;
        initializeUI();
    }

    private void initializeUI() {
        setSize(300, 250);
        setLocationRelativeTo(getParent());

        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = new JLabel("Staff ID:");
        JTextField idField = new JTextField();

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel passwordLabel = new JLabel("Password:");
        JPasswordField passwordField = new JPasswordField();

        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(registerBtn);
        panel.add(cancelBtn);

        registerBtn.addActionListener(e -> {
            String staffId = idField.getText();
            String name = nameField.getText();
            String password = new String(passwordField.getPassword());

            if (staffId.isEmpty() || name.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (app.staffManager.registerStaff(staffId, name, password)) {
                JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Staff ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        add(panel);
    }
}