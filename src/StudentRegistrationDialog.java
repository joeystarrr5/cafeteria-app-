import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentRegistrationDialog extends JDialog {
    private CafeteriaApp app;

    public StudentRegistrationDialog(JDialog parent, CafeteriaApp app) {
        super(parent, "Student Registration", true);
        this.app = app;
        initializeUI();
    }

    private void initializeUI() {
        setSize(300, 200);
        setLocationRelativeTo(getParent());

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = new JLabel("Student ID:");
        JTextField idField = new JTextField();

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(registerBtn);
        panel.add(cancelBtn);

        registerBtn.addActionListener(e -> {
            String studentId = idField.getText();
            String name = nameField.getText();

            if (studentId.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (app.studentManager.registerStudent(studentId, name)) {
                JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Student ID already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        add(panel);
    }
}