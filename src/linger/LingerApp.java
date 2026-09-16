package linger;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import linger.ui.MainFrame;

public class LingerApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) { }
            new MainFrame().setVisible(true);
        });
    }
}
