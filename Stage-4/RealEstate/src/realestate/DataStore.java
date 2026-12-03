package realestate;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * Saves the application's data to CSV files in one folder and loads it back at start-up.
 * Each kind of data has its own file: users, properties, units, applications, leases, payments,
 * work orders and inspection checklists.
 */
public class DataStore {
    private static final String[] USER_HEADER = {"type", "userId", "name", "email", "phoneNumber",
        "password", "active", "employeeId", "specialty", "applicantId", "applicantStatus",
        "tenantId", "leaseStatus", "currentUnitId"};
    private static final String[] PROPERTY_HEADER = {"propertyId", "address", "dwellingType", "ownerId"};
    private static final String[] UNIT_HEADER = {"unitId", "propertyId", "unitNumber", "monthlyRent",
        "vacant", "bedrooms", "bathrooms"};
    private static final String[] APPLICATION_HEADER = {"applicationId", "applicantId", "unitId", "status",
        "submissionDate", "adminComments", "reviewDate", "reviewedByAdminId"};
    private static final String[] LEASE_HEADER = {"leaseId", "tenantId", "unitId", "startDate", "endDate",
        "monthlyRent", "securityDeposit", "status"};
    private static final String[] PAYMENT_HEADER = {"invoiceId", "leaseId", "amountDue", "dueDate",
        "paymentMethod", "paymentDate", "transactionReference"};
    private static final String[] WORK_ORDER_HEADER = {"type", "orderId", "unitId", "description", "status",
        "dateCreated", "approvedBudget", "assignedContractorId", "approved", "inspectorNotes"};
    private static final String[] CHECKLIST_HEADER = {"orderId", "item", "passed"};

    private final Path directory;
    private final UserManager userManager;
    private final PropertyManager propertyManager;
    private final ApplicationManager applicationManager;
    private final LeaseManager leaseManager;
    private final WorkOrderManager workOrderManager;

    public DataStore(Path directory, UserManager userManager, PropertyManager propertyManager,
                     ApplicationManager applicationManager, LeaseManager leaseManager,
                     WorkOrderManager workOrderManager) {
        this.directory = directory;
        this.userManager = userManager;
        this.propertyManager = propertyManager;
        this.applicationManager = applicationManager;
        this.leaseManager = leaseManager;
        this.workOrderManager = workOrderManager;
    }

    /**
     * Returns true if data has been saved to the folder before.
     */
    public boolean hasData() {
        return Files.exists(file("users.csv"));
    }

    /**
     * Writes all data to the CSV files, replacing what was saved before.
     */
    public synchronized void save() {
        try {
            Files.createDirectories(directory);
            saveUsers();
            saveProperties();
            saveApplications();
            saveLeases();
            savePayments();
            saveWorkOrders();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not save data to " + directory.toAbsolutePath(), e);
        }
    }

    /**
     * Reads all data from the CSV files into the managers. Properties and units are read first
     * because tenants refer to their unit.
     */
    public synchronized void load() {
        try {
            loadProperties();
            loadUsers();
            loadApplications();
            loadLeases();
            loadPayments();
            loadWorkOrders();
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read data from " + directory.toAbsolutePath(), e);
        }
    }

    private void saveUsers() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (User user : userManager.getUsers()) {
            String[] row = blankRow(USER_HEADER);
            row[1] = user.getUserId();
            row[2] = user.getName();
            row[3] = user.getEmail();
            row[4] = user.getPhoneNumber();
            row[5] = user.getPassword();
            row[6] = String.valueOf(user.isActive());
            if (user instanceof AdminUser) {
                row[0] = "ADMIN";
                row[7] = ((AdminUser) user).getEmployeeId();
            } else if (user instanceof MaintenanceStaff) {
                row[0] = "MAINTENANCE";
                row[8] = ((MaintenanceStaff) user).getSpecialty();
            } else if (user instanceof Owner) {
                row[0] = "OWNER";
            } else if (user instanceof Tenant) {
                Tenant tenant = (Tenant) user;
                row[0] = "TENANT";
                row[11] = tenant.getTenantId();
                row[12] = tenant.getLeaseStatus();
                row[13] = tenant.getCurrentUnit() == null ? "" : tenant.getCurrentUnit().getUnitId();
            } else if (user instanceof Applicant) {
                Applicant applicant = (Applicant) user;
                row[0] = "APPLICANT";
                row[9] = applicant.getApplicantID();
                row[10] = applicant.getStatus();
            } else {
                row[0] = "USER";
            }
            rows.add(row);
        }
        CsvFile.write(file("users.csv"), USER_HEADER, rows);
    }

    private void loadUsers() throws IOException {
        for (String[] row : readIfPresent("users.csv")) {
            String type = col(row, 0);
            String userId = col(row, 1);
            String name = col(row, 2);
            String email = col(row, 3);
            String phone = col(row, 4);
            String password = col(row, 5);

            User user;
            switch (type) {
                case "ADMIN":
                    user = new AdminUser(userId, name, email, phone, password, col(row, 7));
                    break;
                case "MAINTENANCE":
                    user = new MaintenanceStaff(userId, name, email, phone, password, col(row, 8));
                    break;
                case "OWNER":
                    user = new Owner(userId, name, email, phone, password);
                    break;
                case "TENANT":
                    Tenant tenant = new Tenant(userId, name, email, phone, password, col(row, 11),
                            propertyManager.findUnit(col(row, 13)));
                    tenant.setLeaseStatus(col(row, 12));
                    user = tenant;
                    break;
                case "APPLICANT":
                    Applicant applicant = new Applicant(userId, name, email, phone, password, col(row, 9));
                    applicant.setStatus(col(row, 10));
                    user = applicant;
                    break;
                case "USER":
                    user = new User(userId, name, email, phone, password);
                    break;
                default:
                    throw new IllegalStateException("Unknown user type '" + type + "' in users.csv");
            }
            user.setActive(Boolean.parseBoolean(col(row, 6)));
            userManager.addUser(user);
        }
    }

    private void saveProperties() throws IOException {
        List<String[]> propertyRows = new ArrayList<>();
        List<String[]> unitRows = new ArrayList<>();
        for (Property property : propertyManager.getProperties()) {
            propertyRows.add(new String[]{property.getPropertyId(), property.getAddress(),
                property.getDwellingType(), property.getOwnerId()});
            for (Unit unit : property.getUnits()) {
                unitRows.add(new String[]{unit.getUnitId(), unit.getPropertyId(), unit.getUnitNumber(),
                    String.valueOf(unit.getRentAmount()), String.valueOf(unit.isVacant()),
                    String.valueOf(unit.getBedrooms()), String.valueOf(unit.getBathrooms())});
            }
        }
        CsvFile.write(file("properties.csv"), PROPERTY_HEADER, propertyRows);
        CsvFile.write(file("units.csv"), UNIT_HEADER, unitRows);
    }

    private void loadProperties() throws IOException {
        for (String[] row : readIfPresent("properties.csv")) {
            propertyManager.restoreProperty(new Property(col(row, 0), col(row, 1), col(row, 2),
                    nullIfBlank(col(row, 3))));
        }
        for (String[] row : readIfPresent("units.csv")) {
            Unit unit = new Unit(col(row, 0), col(row, 2), Double.parseDouble(col(row, 3)),
                    Integer.parseInt(col(row, 5)), Integer.parseInt(col(row, 6)), col(row, 1));
            if (!Boolean.parseBoolean(col(row, 4))) {
                unit.markOccupied();
            }
            if (!propertyManager.restoreUnit(unit)) {
                throw new IllegalStateException("Unit " + unit.getUnitId()
                        + " in units.csv refers to unknown property " + unit.getPropertyId());
            }
        }
    }

    private void saveApplications() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Application app : applicationManager.getApplications()) {
            rows.add(new String[]{app.getApplicationID(), app.getApplicantId(), app.getUnitId(),
                app.getStatus(), formatDate(app.getSubmissionDate()), app.getAdminComments(),
                formatDate(app.getReviewDate()), app.getReviewedByAdminID()});
        }
        CsvFile.write(file("applications.csv"), APPLICATION_HEADER, rows);
    }

    private void loadApplications() throws IOException {
        for (String[] row : readIfPresent("applications.csv")) {
            Application app = new Application(col(row, 0), parseDate(col(row, 4)), col(row, 3));
            app.setApplicantAndUnit(col(row, 1), col(row, 2));
            app.setAdminComments(nullIfBlank(col(row, 5)));
            app.setReviewDate(parseDate(col(row, 6)));
            app.setReviewedByAdminID(nullIfBlank(col(row, 7)));
            applicationManager.restoreApplication(app);
        }
    }

    private void saveLeases() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Lease lease : leaseManager.getLeases()) {
            rows.add(new String[]{lease.getLeaseId(), lease.getTenantId(), lease.getUnitId(),
                formatDate(lease.getStartDate()), formatDate(lease.getEndDate()),
                String.valueOf(lease.getMonthlyRent()), String.valueOf(lease.getSecurityDeposit()),
                lease.getStatus()});
        }
        CsvFile.write(file("leases.csv"), LEASE_HEADER, rows);
    }

    private void loadLeases() throws IOException {
        for (String[] row : readIfPresent("leases.csv")) {
            Lease lease = new Lease(col(row, 0), parseDate(col(row, 3)), parseDate(col(row, 4)),
                    Double.parseDouble(col(row, 5)), Double.parseDouble(col(row, 6)),
                    col(row, 1), col(row, 2));
            lease.setStatus(col(row, 7));
            leaseManager.restoreLease(lease);
        }
    }

    private void savePayments() throws IOException {
        List<String[]> rows = new ArrayList<>();
        for (Payment payment : leaseManager.getPayments()) {
            rows.add(new String[]{payment.getInvoiceId(), payment.getLeaseId(),
                String.valueOf(payment.getAmountDue()), formatDate(payment.getDueDate()),
                payment.getPaymentMethod(), formatDate(payment.getPaymentDate()),
                payment.getTransactionReference()});
        }
        CsvFile.write(file("payments.csv"), PAYMENT_HEADER, rows);
    }

    private void loadPayments() throws IOException {
        for (String[] row : readIfPresent("payments.csv")) {
            Invoice invoice = new Invoice(col(row, 0), col(row, 1), Double.parseDouble(col(row, 2)),
                    parseDate(col(row, 3)));
            leaseManager.restorePayment(new Payment(invoice, col(row, 4), col(row, 6),
                    parseDate(col(row, 5))));
        }
    }

    private void saveWorkOrders() throws IOException {
        List<String[]> orderRows = new ArrayList<>();
        List<String[]> checklistRows = new ArrayList<>();
        for (WorkOrder order : workOrderManager.getWorkOrders()) {
            String[] row = blankRow(WORK_ORDER_HEADER);
            row[1] = order.getOrderId();
            row[2] = order.getUnitId();
            row[3] = order.getDescription();
            row[4] = order.getStatus();
            row[5] = formatDate(order.getDateCreated());
            if (order instanceof ManagerWorkOrder) {
                ManagerWorkOrder managerOrder = (ManagerWorkOrder) order;
                row[0] = "MANAGER";
                row[6] = String.valueOf(managerOrder.getApprovedBudget());
                row[7] = managerOrder.getAssignedContractorId();
                row[8] = String.valueOf(managerOrder.isApproved());
            } else {
                row[0] = "BASIC";
            }
            if (order instanceof Inspection) {
                Inspection inspection = (Inspection) order;
                row[0] = "INSPECTION";
                row[9] = inspection.getInspectorNotes();
                for (Map.Entry<String, Boolean> item : inspection.getChecklist().entrySet()) {
                    checklistRows.add(new String[]{order.getOrderId(), item.getKey(),
                        String.valueOf(item.getValue())});
                }
            }
            orderRows.add(row);
        }
        CsvFile.write(file("work_orders.csv"), WORK_ORDER_HEADER, orderRows);
        CsvFile.write(file("inspection_checklists.csv"), CHECKLIST_HEADER, checklistRows);
    }

    private void loadWorkOrders() throws IOException {
        for (String[] row : readIfPresent("work_orders.csv")) {
            String type = col(row, 0);
            String orderId = col(row, 1);
            String unitId = col(row, 2);
            String description = col(row, 3);

            WorkOrder order;
            switch (type) {
                case "INSPECTION":
                    Inspection inspection = new Inspection(orderId, unitId, description,
                            Double.parseDouble(col(row, 6)));
                    inspection.setInspectorNotes(nullIfBlank(col(row, 9)));
                    order = inspection;
                    break;
                case "MANAGER":
                    order = new ManagerWorkOrder(orderId, unitId, description,
                            Double.parseDouble(col(row, 6)));
                    break;
                case "BASIC":
                    order = new WorkOrder(orderId, unitId, description);
                    break;
                default:
                    throw new IllegalStateException("Unknown work order type '" + type
                            + "' in work_orders.csv");
            }
            if (order instanceof ManagerWorkOrder) {
                ((ManagerWorkOrder) order).restoreAssignment(nullIfBlank(col(row, 7)),
                        Boolean.parseBoolean(col(row, 8)));
            }
            order.restoreState(col(row, 4), parseDate(col(row, 5)));
            workOrderManager.restoreWorkOrder(order);
        }

        for (String[] row : readIfPresent("inspection_checklists.csv")) {
            WorkOrder order = workOrderManager.findWorkOrder(col(row, 0));
            if (order instanceof Inspection) {
                ((Inspection) order).addChecklistItem(col(row, 1), Boolean.parseBoolean(col(row, 2)));
            }
        }
    }

    private List<String[]> readIfPresent(String fileName) throws IOException {
        Path path = file(fileName);
        return Files.exists(path) ? CsvFile.read(path) : new ArrayList<>();
    }

    private Path file(String fileName) {
        return directory.resolve(fileName);
    }

    private static String[] blankRow(String[] header) {
        String[] row = new String[header.length];
        Arrays.fill(row, "");
        return row;
    }

    private static String col(String[] row, int index) {
        return index < row.length ? row[index] : "";
    }

    private static String nullIfBlank(String value) {
        return value == null || value.isEmpty() ? null : value;
    }

    private static String formatDate(Date date) {
        return date == null ? "" : date.toInstant().toString();
    }

    private static Date parseDate(String value) {
        return value == null || value.isEmpty() ? null : Date.from(Instant.parse(value));
    }
}
