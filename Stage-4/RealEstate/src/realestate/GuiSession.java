package realestate;

/**
 * Connects the GUI to the application's login and logout logic.
 */
public interface GUISession {
    enum LoginResult {
        SUCCESS, MAINTENANCE_SUCCESS, INVALID_CREDENTIALS, UNSUPPORTED_ROLE, ALREADY_LOGGED_IN
    }

    LoginResult login(String email, String password);

    boolean logout();

    GUIPropertyService properties();

    GUIUserService users();

    MaintenanceStaff maintenanceStaff();

    WorkOrderManager maintenanceWorkOrders();
}
