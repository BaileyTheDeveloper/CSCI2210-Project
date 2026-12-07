package realestate;

import java.awt.Component;
import java.io.UncheckedIOException;
import javax.swing.JFrame;

/** Common dialog and session handling for the role menus. */
final class RoleMenuSupport {
    private RoleMenuSupport() {
    }

    static boolean connected(Component parent, GuiContext context) {
        if (context == null) {
            GUIMessageDialog.show(parent, "Not connected", "Run RealEstate and sign in first.");
            return false;
        }
        return true;
    }

    static void open(JFrame parent, JFrame child) {
        parent.setVisible(false);
        child.setVisible(true);
    }

    static boolean save(Component parent, GuiContext context) {
        try {
            context.save();
            return true;
        } catch (UncheckedIOException ex) {
            GUIMessageDialog.show(parent, "Save failed", "Changes remain in memory but could not be saved: "
                    + ex.getMessage() + "\nSaving will be retried on logout.");
            return false;
        }
    }

    static void close(JFrame window, GuiContext context, GUILoginForm login, UserSession session) {
        if (context != null && context.hasUnsavedChanges() && !save(window, context)) {
            return;
        }
        if (context != null && session != null && !context.sessions.terminateSession(session.getSessionId())) {
            GUIMessageDialog.show(window, "Session error", "The session could not be closed.");
            return;
        }
        if (login != null) {
            login.setVisible(true);
        }
        window.dispose();
    }
}
