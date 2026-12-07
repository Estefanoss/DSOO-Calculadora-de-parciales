import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class App {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            try {
                new GestorAcademicoGUI();
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(
                        null,
                        "No se pudo iniciar la aplicación:\n" + ex.getMessage(),
                        "Error al iniciar",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }
}