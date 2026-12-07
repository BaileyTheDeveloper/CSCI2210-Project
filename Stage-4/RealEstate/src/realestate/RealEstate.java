package realestate;

import java.nio.file.Paths;
import javax.swing.SwingUtilities;

/** Starts the CSV-backed GUI. */
public final class RealEstate {
    private RealEstate() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                GuiContext context = new GuiContext(Paths.get("data"));
                new GUILoginForm(context).setVisible(true);
            } catch (RuntimeException ex) {
                GUIMessageDialog.show(null, "Startup failed", "Could not load the application data: "
                        + ex.getMessage());
            }
        });
    }
}
