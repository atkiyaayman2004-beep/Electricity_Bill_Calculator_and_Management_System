import javax.swing.*;
import java.awt.GridLayout;
import java.util.Arrays;

public class ForgotPasswordFrame extends JPanel {
    public ForgotPasswordFrame(UserLogin auth, Runnable back) {
        setLayout(new GridLayout(0, 2, 14, 14));
        setBorder(BorderFactory.createEmptyBorder(70, 90, 70, 90));
        setBackground(AppTheme.SURFACE);

        JTextField email = new JTextField();
        JTextField otp = new JTextField();
        JPasswordField password = new JPasswordField();
        JPasswordField confirmPassword = new JPasswordField();
        JButton send = new JButton("Send OTP");
        JButton verify = new JButton("Verify OTP");
        JButton reset = new JButton("Reset Password");
        JButton goBack = new JButton("Back to Login");

        add(new JLabel("Registered email"));
        add(email);
        add(send);
        add(new JLabel("OTP"));
        add(otp);
        add(verify);
        add(new JLabel("New password"));
        add(password);
        add(new JLabel("Confirm password"));
        add(confirmPassword);
        AppTheme.styleButton(send, true);
        AppTheme.styleButton(verify, false);
        AppTheme.styleButton(reset, true);
        AppTheme.styleButton(goBack, false);
        add(reset);
        add(goBack);

        final boolean[] verified = {false};
        send.addActionListener(event -> {
            verified[0] = false;
            JOptionPane.showMessageDialog(this, auth.requestOtp(email.getText()));
        });
        verify.addActionListener(event -> {
            verified[0] = auth.verifyOtp(otp.getText());
            String message = verified[0]
                    ? "OTP verified"
                    : "OTP invalid, expired or attempts exhausted.";
            JOptionPane.showMessageDialog(this, message);
        });
        reset.addActionListener(event -> {
            if (!verified[0]) {
                JOptionPane.showMessageDialog(this, "Verify the OTP first.");
                return;
            }

            char[] enteredPassword = password.getPassword();
            char[] confirmedPassword = confirmPassword.getPassword();
            String result = auth.resetPassword(
                    enteredPassword,
                    confirmedPassword
            );
            JOptionPane.showMessageDialog(this, result);
            Arrays.fill(enteredPassword, '\0');
            Arrays.fill(confirmedPassword, '\0');
            password.setText("");
            confirmPassword.setText("");
            verified[0] = false;
        });
        goBack.addActionListener(event -> {
            auth.logout();
            back.run();
        });
    }
}
