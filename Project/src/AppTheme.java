import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.UIManager;

/** Shared colors and styling for the Swing screens. */
public final class AppTheme {
    public static final Color BACKGROUND = new Color(243, 247, 251);
    public static final Color SURFACE = Color.WHITE;
    public static final Color PRIMARY = new Color(27, 100, 145);
    public static final Color PRIMARY_DARK = new Color(20, 77, 113);
    public static final Color TEXT = new Color(35, 48, 61);
    public static final Color MUTED = new Color(102, 119, 136);
    public static final Color BORDER = new Color(218, 227, 235);

    private AppTheme() {
    }

    public static void apply() {
        Font regular = new Font("Segoe UI", Font.PLAIN, 14);
        Font bold = new Font("Segoe UI", Font.BOLD, 14);

        UIManager.put("Panel.background", BACKGROUND);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Label.font", regular);
        UIManager.put("Button.font", bold);
        UIManager.put("Button.background", PRIMARY);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.focus", BACKGROUND);
        UIManager.put("TextField.font", regular);
        UIManager.put("PasswordField.font", regular);
        UIManager.put("TextArea.font", new Font("Consolas", Font.PLAIN, 14));
        UIManager.put("TextField.background", SURFACE);
        UIManager.put("PasswordField.background", SURFACE);
        UIManager.put("TextArea.background", SURFACE);
        UIManager.put("OptionPane.messageFont", regular);
        UIManager.put("OptionPane.buttonFont", bold);
    }

    public static void styleButton(JButton button, boolean primary) {
        button.setFont(new Font("Segoe UI", Font.BOLD, 14));
        button.setBackground(primary ? PRIMARY : SURFACE);
        button.setForeground(primary ? Color.WHITE : PRIMARY_DARK);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                        primary ? PRIMARY : BORDER,
                        1
                ),
                BorderFactory.createEmptyBorder(9, 16, 9, 16)
        ));
        button.setOpaque(true);
    }
}
