import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        try {
            SwingUtilities.invokeLater(() -> {
                try {
                    new UGRouteAppGUI().setVisible(true);
                } catch (Throwable t) {
                    javax.swing.JOptionPane.showMessageDialog(null,
                            "An error occurred: " + t.getMessage(),
                            "Application Error",
                            javax.swing.JOptionPane.ERROR_MESSAGE);
                    t.printStackTrace();
                }
            });
        } catch (Throwable t) {
            javax.swing.JOptionPane.showMessageDialog(null,
                    "An error occurred: " + t.getMessage(),
                    "Application Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            t.printStackTrace();
        }
    }
}
