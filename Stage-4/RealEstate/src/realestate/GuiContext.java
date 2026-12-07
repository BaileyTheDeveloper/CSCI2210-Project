package realestate;

import java.nio.file.Path;

/**
 * Connects the GUI forms to the existing managers and CSV store.
 */
final class GuiContext {
    final UserManager users;
    final PropertyManager properties;
    final ApplicationManager applications;
    final LeaseManager leases;
    final WorkOrderManager workOrders;
    final RegistrationService registration;
    final ApplicationApprovalService approvals;
    final SessionManager sessions;
    final LoginHandler login;
    final ReportService reports;
    private final DataStore dataStore;
    private boolean unsavedChanges;

    GuiContext(Path dataDirectory) {
        users = new UserManager();
        properties = new PropertyManager();
        applications = new ApplicationManager(users);
        leases = new LeaseManager();
        workOrders = new WorkOrderManager(users);
        registration = new RegistrationService(users);
        approvals = new ApplicationApprovalService(applications, users, properties, leases);
        sessions = new SessionManager();
        login = new LoginHandler(users, sessions);
        reports = new ReportService(properties, leases);

        dataStore = new DataStore(dataDirectory, users, properties, applications, leases, workOrders);
        if (dataStore.hasData()) {
            dataStore.load();
        } else {
            new SampleData(users, registration, properties, applications, approvals, leases, workOrders).load();
            save();
        }
    }

    void save() {
        dataStore.save();
        unsavedChanges = false;
    }

    void markUnsavedChanges() {
        unsavedChanges = true;
    }

    boolean hasUnsavedChanges() {
        return unsavedChanges;
    }
}
