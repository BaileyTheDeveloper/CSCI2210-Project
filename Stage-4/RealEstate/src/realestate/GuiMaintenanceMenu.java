package realestate;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

/**
 * Maintenance menu form. Lets maintenance staff view and update the work orders assigned to them.
 */
public class GUIMaintenanceMenu extends JFrame {

    private GUISession session;
    private GUILogInForm loginForm;
    private WorkOrderManager workOrderManager;
    private MaintenanceStaff staff;

    private static final String[] COLUMNS = {"Order ID", "Type", "Unit", "Status", "Description",
        "Inspector Notes", "Checklist"};

    // UI Components
    private JLabel headerLabel;
    private JTable workOrderTable;
    private JComboBox<String> orderIdDropdown;
    private JComboBox<String> statusDropdown;
    private JTextField notesField;
    private JTextField checklistItemField;
    private JCheckBox passedCheckbox;

    /**
     * No-arg constructor for standalone previewing (matches GUIAdminMenu).
     */
    public GUIMaintenanceMenu() {
        initComponents();
    }

    /**
     * Main constructor called by GUILogInForm upon maintenance staff login.
     */
    public GUIMaintenanceMenu(GUISession session, GUILogInForm loginForm,
                              WorkOrderManager workOrderManager, MaintenanceStaff staff) {
        this();
        this.session = Objects.requireNonNull(session);
        this.loginForm = Objects.requireNonNull(loginForm);
        this.workOrderManager = Objects.requireNonNull(workOrderManager);
        this.staff = Objects.requireNonNull(staff);

        headerLabel.setText("Maintenance Menu - " + staff.getUserId());
        refreshWorkOrders();
    }

    private void initComponents() {
        setTitle("Maintenance Menu");
        setSize(650, 520);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL: Header & Logout ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        headerLabel = new JLabel("Maintenance Menu");
        headerLabel.setFont(new Font("Arial", Font.PLAIN, 28));

        JButton logoutBtn = new JButton("Log out");
        logoutBtn.addActionListener(this::LogoutBtnActionPerformed);

        topPanel.add(headerLabel, BorderLayout.WEST);
        topPanel.add(logoutBtn, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER PANEL: Work Order Display ---
        workOrderTable = GUITables.createTable(COLUMNS, List.of());
        JScrollPane scrollPane = GUITables.scroll(workOrderTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("My Assigned Work Orders"));
        add(scrollPane, BorderLayout.CENTER);

        // --- BOTTOM PANEL: Actions ---
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.Y_AXIS));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        // 1. Order Selection Row
        JPanel selectPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        selectPanel.add(new JLabel("Select Work Order ID:"));
        orderIdDropdown = new JComboBox<>();
        orderIdDropdown.setPreferredSize(new Dimension(160, 25));
        selectPanel.add(orderIdDropdown);

        JButton refreshBtn = new JButton("Refresh List");
        refreshBtn.addActionListener(e -> refreshWorkOrders());
        selectPanel.add(refreshBtn);
        bottomPanel.add(selectPanel);

        // 2. Status Update Row
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        statusPanel.setBorder(BorderFactory.createTitledBorder("Update Work Order Status"));
        statusPanel.add(new JLabel("New Status:"));
        statusDropdown = new JComboBox<>(new String[]{"IN_PROGRESS", "COMPLETED"});
        statusPanel.add(statusDropdown);

        JButton updateStatusBtn = new JButton("Update Status");
        updateStatusBtn.addActionListener(e -> handleUpdateStatus());
        statusPanel.add(updateStatusBtn);
        bottomPanel.add(statusPanel);

        // 3. Inspection Details Row
        JPanel inspectionPanel = new JPanel(new GridLayout(3, 2, 5, 5));
        inspectionPanel.setBorder(BorderFactory.createTitledBorder("Inspection Details (Inspections Only)"));

        inspectionPanel.add(new JLabel("Inspector Notes:"));
        notesField = new JTextField();
        inspectionPanel.add(notesField);

        inspectionPanel.add(new JLabel("Checklist Item Name:"));
        checklistItemField = new JTextField();
        inspectionPanel.add(checklistItemField);

        passedCheckbox = new JCheckBox("Item Passed");
        inspectionPanel.add(passedCheckbox);

        JButton updateInspectionBtn = new JButton("Save Inspection Details");
        updateInspectionBtn.addActionListener(e -> handleUpdateInspection());
        inspectionPanel.add(updateInspectionBtn);

        bottomPanel.add(inspectionPanel);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void refreshWorkOrders() {
        orderIdDropdown.removeAllItems();
        List<String[]> rows = new java.util.ArrayList<>();

        if (workOrderManager != null && staff != null) {
            for (WorkOrder order : workOrderManager.getWorkOrdersAssignedTo(staff.getUserId())) {
                orderIdDropdown.addItem(order.getOrderId());
                String[] base = workOrderManager.tableRow(order);
                String notes = "";
                String checklist = "";
                if (order instanceof Inspection) {
                    Inspection insp = (Inspection) order;
                    notes = insp.getInspectorNotes() == null ? "None" : insp.getInspectorNotes();
                    checklist = insp.getChecklist().toString();
                }
                rows.add(new String[]{base[0], base[1], base[2], base[3], base[4], notes, checklist});
            }
        }
        GUITables.setRows(workOrderTable, COLUMNS, rows);
    }

    private void handleUpdateStatus() {
        if (session == null || workOrderManager == null || staff == null) {
            JOptionPane.showMessageDialog(this,
                    "No session is connected. Run the project and log in first.");
            return;
        }

        String selectedId = (String) orderIdDropdown.getSelectedItem();
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "No work order selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        WorkOrder order = workOrderManager.findWorkOrder(selectedId);
        if (order == null || !workOrderManager.getWorkOrdersAssignedTo(staff.getUserId()).contains(order)) {
            JOptionPane.showMessageDialog(this, "That work order is not assigned to you.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String newStatus = (String) statusDropdown.getSelectedItem();
        order.updateStatus(newStatus);

        JOptionPane.showMessageDialog(this, "Work order " + order.getOrderId() + " is now " + order.getStatus() + ".");
        refreshWorkOrders();
    }

    private void handleUpdateInspection() {
        if (session == null || workOrderManager == null || staff == null) {
            JOptionPane.showMessageDialog(this,
                    "No session is connected. Run the project and log in first.");
            return;
        }

        String selectedId = (String) orderIdDropdown.getSelectedItem();
        if (selectedId == null) {
            JOptionPane.showMessageDialog(this, "No work order selected.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        WorkOrder order = workOrderManager.findWorkOrder(selectedId);
        if (!(order instanceof Inspection) || !workOrderManager.getWorkOrdersAssignedTo(staff.getUserId()).contains(order)) {
            JOptionPane.showMessageDialog(this, "Selected order is not an Inspection assigned to you.", "Invalid Order", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Inspection inspection = (Inspection) order;

        String notes = notesField.getText().trim();
        if (!notes.isEmpty()) {
            inspection.setInspectorNotes(notes);
        }

        String item = checklistItemField.getText().trim();
        if (!item.isEmpty()) {
            boolean passed = passedCheckbox.isSelected();
            inspection.addChecklistItem(item, passed);
        }

        notesField.setText("");
        checklistItemField.setText("");
        passedCheckbox.setSelected(false);

        JOptionPane.showMessageDialog(this, "Inspection details updated successfully.");
        refreshWorkOrders();
    }

    private void LogoutBtnActionPerformed(java.awt.event.ActionEvent evt) {
        if (session == null || loginForm == null) {
            JOptionPane.showMessageDialog(this,
                    "No session is connected. Run the project and log in first.");
        } else if (!session.logout()) {
            JOptionPane.showMessageDialog(this, "Could not log out: no active session.");
        } else {
            loginForm.setVisible(true);
            dispose();
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GUIMaintenanceMenu().setVisible(true));
    }
}
