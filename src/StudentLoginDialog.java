import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class StudentLoginDialog extends JDialog {
    private CafeteriaApp app;

    public StudentLoginDialog(JFrame parent, CafeteriaApp app) {
        super(parent, "Student Login", true);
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

        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register");
        JButton cancelBtn = new JButton("Cancel");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(new JLabel());
        panel.add(new JLabel());
        panel.add(loginBtn);
        panel.add(registerBtn);
        panel.add(cancelBtn);

        loginBtn.addActionListener(e -> {
            String studentId = idField.getText();
            Student student = app.studentManager.get(studentId);
            if (student != null) {
                StudentDashboardFrame dashboard = new StudentDashboardFrame(app, student);
                dashboard.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Student ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        registerBtn.addActionListener(e -> {
            StudentRegistrationDialog registration = new StudentRegistrationDialog(this, app);
            registration.setVisible(true);
        });

        cancelBtn.addActionListener(e -> dispose());

        add(panel);
    }
}