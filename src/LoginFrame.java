import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private CafeteriaApp app;

    public LoginFrame(CafeteriaApp app) {
        this.app = app;
        initializeUI();
    }

    private void initializeUI() {
        setTitle("University Cafeteria System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("University Cafeteria System", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));

        JButton studentBtn = new JButton("Student Login");
        JButton staffBtn = new JButton("Staff Login");

        studentBtn.addActionListener(e -> openStudentLogin());
        staffBtn.addActionListener(e -> openStaffLogin());

        panel.add(titleLabel);
        panel.add(studentBtn);
        panel.add(staffBtn);

        add(panel);
    }

    private void openStudentLogin() {
        StudentLoginDialog studentLogin = new StudentLoginDialog(this, app);
        studentLogin.setVisible(true);
    }

    private void openStaffLogin() {
        StaffLoginDialog staffLogin = new StaffLoginDialog(this, app);
        staffLogin.setVisible(true);
    }
}