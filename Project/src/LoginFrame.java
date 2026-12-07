import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.Arrays;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class LoginFrame extends JFrame {
    private final CardLayout cards = new CardLayout();
    private final JPanel root = new JPanel(cards);
    private final UserLogin auth;
    private final DashboardFrame dashboard;

    public LoginFrame(
            UserLogin auth,
            Customer_Registration customers,
            Enter_Electricity_Usage usage,
            Calculate_Electricity_Bill bills,
            View_Bill_Details view,
            Search_Customer search,
            Bill_History history,
            Electricity_Bill_Summary_Report summary
    ) {
        super("Electricity Bill Calculator and Management System");
        this.auth = auth;
        dashboard = new DashboardFrame(
                this,
                auth,
                customers,
                usage,
                bills,
                view,
                search,
                history,
                summary
        );

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 560);
        setMinimumSize(new java.awt.Dimension(720, 500));
        setLocationRelativeTo(null);

        buildLogin();
        root.add(
                new RegistrationFrame(auth, () -> cards.show(root, "login")),
                "register"
        );
        root.add(
                new ForgotPasswordFrame(auth, () -> cards.show(root, "login")),
                "forgot"
        );
        root.add(dashboard, "dashboard");
        setContentPane(root);
    }

    private void buildLogin() {
        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(AppTheme.BACKGROUND);

        JLabel title = new JLabel(
                "Electricity Management",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Segoe UI", Font.BOLD, 27));
        title.setForeground(AppTheme.PRIMARY_DARK);

        JLabel subtitle = new JLabel(
                "Sign in to manage your electricity services",
                SwingConstants.CENTER
        );
        subtitle.setForeground(AppTheme.MUTED);

        JPanel heading = new JPanel(new BorderLayout(0, 8));
        heading.setOpaque(false);
        heading.add(title, BorderLayout.CENTER);
        heading.add(subtitle, BorderLayout.SOUTH);
        heading.setBorder(BorderFactory.createEmptyBorder(35, 20, 25, 20));
        page.add(heading, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBackground(AppTheme.SURFACE);
        form.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.BORDER),
                BorderFactory.createEmptyBorder(28, 32, 28, 32)
        ));

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(9, 8, 9, 8);
        constraints.fill = GridBagConstraints.HORIZONTAL;

        JTextField identifier = new JTextField(24);
        JPasswordField password = new JPasswordField(24);
        addFormRow(form, constraints, 0, "Username, email or phone", identifier);
        addFormRow(form, constraints, 1, "Password", password);

        JButton login = new JButton("Login");
        JButton register = new JButton("Create account");
        JButton forgot = new JButton("Forgot password");
        JButton exit = new JButton("Exit");
        AppTheme.styleButton(login, true);
        AppTheme.styleButton(register, false);
        AppTheme.styleButton(forgot, false);
        AppTheme.styleButton(exit, false);

        addButton(form, constraints, 2, 0, login);
        addButton(form, constraints, 2, 1, register);
        addButton(form, constraints, 3, 0, forgot);
        addButton(form, constraints, 3, 1, exit);

        JPanel center = new JPanel(new GridBagLayout());
        center.setOpaque(false);
        center.add(form);
        page.add(center, BorderLayout.CENTER);

        login.addActionListener(event -> {
            char[] enteredPassword = password.getPassword();
            User user = auth.login(identifier.getText(), enteredPassword);
            Arrays.fill(enteredPassword, '\0');
            password.setText("");

            if (user == null) {
                JOptionPane.showMessageDialog(this, "Incorrect credentials.");
            } else {
                dashboard.setUser(user);
                cards.show(root, "dashboard");
            }
        });
        register.addActionListener(event -> cards.show(root, "register"));
        forgot.addActionListener(event -> cards.show(root, "forgot"));
        exit.addActionListener(event -> dispose());

        root.add(page, "login");
    }

    private void addFormRow(
            JPanel form,
            GridBagConstraints constraints,
            int row,
            String labelText,
            JTextField field
    ) {
        constraints.gridy = row;
        constraints.gridx = 0;
        constraints.weightx = 0;
        JLabel label = new JLabel(labelText);
        label.setForeground(AppTheme.MUTED);
        form.add(label, constraints);

        constraints.gridx = 1;
        constraints.weightx = 1;
        form.add(field, constraints);
    }

    private void addButton(
            JPanel form,
            GridBagConstraints constraints,
            int row,
            int column,
            JButton button
    ) {
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.weightx = 1;
        form.add(button, constraints);
    }

    public void showLogin() {
        auth.logout();
        cards.show(root, "login");
    }
}
