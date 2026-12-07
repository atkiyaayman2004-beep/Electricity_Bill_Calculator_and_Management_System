import javax.swing.*;
import java.awt.GridLayout;
import java.util.Arrays;

public class RegistrationFrame extends JPanel {
    public RegistrationFrame(UserLogin auth, Runnable back) {
        setLayout(new GridLayout(0, 2, 14, 14));
        setBorder(BorderFactory.createEmptyBorder(70, 90, 70, 90));
        setBackground(AppTheme.SURFACE);

        JTextField username = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();
        JPasswordField password = new JPasswordField();
        JPasswordField confirmPassword = new JPasswordField();

        add(new JLabel("Username"));
        add(username);
        add(new JLabel("Email"));
        add(email);
        add(new JLabel("Phone"));
        add(phone);
        add(new JLabel("Password"));
        add(password);
        add(new JLabel("Confirm password"));
        add(confirmPassword);

        JButton register = new JButton("Register");
        JButton goBack = new JButton("Back to Login");
        AppTheme.styleButton(register, true);
        AppTheme.styleButton(goBack, false);
        add(register);
        add(goBack);

        register.addActionListener(event -> {
            char[] enteredPassword = password.getPassword();
            char[] confirmedPassword = confirmPassword.getPassword();
            String result = auth.register(
                    username.getText(),
                    email.getText(),
                    phone.getText(),
                    enteredPassword,
                    confirmedPassword
            );
            JOptionPane.showMessageDialog(this, result);
            Arrays.fill(enteredPassword, '\0');
            Arrays.fill(confirmedPassword, '\0');
            password.setText("");
            confirmPassword.setText("");
        });
        goBack.addActionListener(event -> back.run());
    }
}
