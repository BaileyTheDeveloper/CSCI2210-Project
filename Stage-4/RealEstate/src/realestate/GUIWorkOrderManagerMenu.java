package realestate;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.Objects;

/**
 * GUI screen for WorkOrderManager.
 * Lets admins/managers view, filter, and create standard WorkOrders or Inspections.
 */
public class GUIWorkOrderManagerMenu extends JFrame {

    private WorkOrderManager workOrderManager;
    private JFrame parentMenu;

    // UI Components
    private JTextArea displayArea;
    private JComboBox<String> filterTypeDropdown;
    private JTextField filterValueField;
    private JComboBox<String> orderTypeDropdown;
    private JTextField unitIdField;
    private JTextField descriptionField;
    private JTextField budgetField;

    /**
     * No-arg constructor for standalone previewing (matches GUIAdminMenu).
     */
    public GUIWorkOrderManagerMenu() {
        initComponents();
    }

    /**
     * Main constructor called from a parent screen (e.g., GUIAdminMenu's "Manage work orders").
     */
    public GUIWorkOrderManagerMenu(WorkOrderManager workOrderManager, JFrame parentMenu) {
        this();
        this.workOrderManager = Objects.requireNonNull(workOrderManager);
        this.parentMenu = parentMenu;
        refreshOrderList(workOrderManager.getWorkOrders());
    }

    private void initComponents() {
        setTitle("Work Order Management");
        setSize(720, 560);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL: Header & Back ---
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        JLabel headerLabel = new JLabel("Work Order Management");
        headerLabel.setFont(new Font("Arial", Font.PLAIN, 28));

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> handleBack());

        topPanel.add(headerLabel, BorderLayout.WEST);
        topPanel.add(backBtn, BorderLayout.EAST);
        add(topPanel, BorderLayout.NORTH);

        // --- CENTER PANEL: Filter Bar + Work Order List ---
        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 15));

        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.add(new JLabel("Filter By:"));
        filterTypeDropdown = new JComboBox<>(new String[]{"All Orders", "Unit ID", "Assigned Staff ID", "Order ID"});
        filterPanel.add(filterTypeDropdown);

        filterValueField = new JTextField(14);
        filterPanel.add(filterValueField);

        JButton searchBtn = new JButton("Search / Filter");
        searchBtn.addActionListener(e -> handleFilter());
        filterPanel.add(searchBtn);

        JButton showAllBtn = new JButton("Show All");
        showAllBtn.addActionListener(e -> {
            filterTypeDropdown.setSelectedIndex(0);
            filterValueField.setText("");
            handleFilter();
        });
        filterPanel.add(showAllBtn);

        centerPanel.add(filterPanel, BorderLayout.NORTH);

        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(displayArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Work Orders & Inspections"));
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        add(centerPanel, BorderLayout.CENTER);

        // --- BOTTOM PANEL: Create WorkOrder / Inspection ---
        JPanel createPanel = new JPanel(new GridLayout(3, 4, 8, 8));
        createPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 15, 15, 15),
                BorderFactory.createTitledBorder("Create New Work Order or Inspection")
        ));

        createPanel.add(new JLabel("Order Type:"));
        orderTypeDropdown = new JComboBox<>(new String[]{"Standard Work Order", "Inspection"});
        orderTypeDropdown.addActionListener(e -> toggleBudgetField());
        createPanel.add(orderTypeDropdown);

        createPanel.add(new JLabel("Unit ID:"));
        unitIdField = new JTextField();
        createPanel.add(unitIdField);

        createPanel.add(new JLabel("Description:"));
        descriptionField = new JTextField();
        createPanel.add(descriptionField);

        createPanel.add(new JLabel("Inspection Budget ($):"));
        budgetField = new JTextField("0.00");
        budgetField.setEnabled(false); // Enabled only when "Inspection" is selected
        createPanel.add(budgetField);

        createPanel.add(new JLabel(""));
        createPanel.add(new JLabel(""));
        createPanel.add(new JLabel(""));

        JButton createBtn = new JButton("Create Order");
        createBtn.addActionListener(e -> handleCreateOrder());
        createPanel.add(createBtn);

        add(createPanel, BorderLayout.SOUTH);
    }

    private void toggleBudgetField() {
        boolean isInspection = "Inspection".equals(orderTypeDropdown.getSelectedItem());
        budgetField.setEnabled(isInspection);
        if (!isInspection) {
            budgetField.setText("0.00");
        }
    }

    private void refreshOrderList(List<WorkOrder> orders) {
        if (workOrderManager == null) {
            displayArea.setText("No WorkOrderManager connected. Run the project and log in first.");
            return;
        }
        if (orders.isEmpty()) {
            displayArea.setText("No matching work orders found.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (WorkOrder order : orders) {
            sb.append(workOrderManager.describe(order)).append("\n");
        }
        displayArea.setText(sb.toString());
    }

    private void handleFilter() {
        if (workOrderManager == null) {
            JOptionPane.showMessageDialog(this, "No WorkOrderManager connected. Run the project and log in first.");
            return;
        }

        String filterType = (String) filterTypeDropdown.getSelectedItem();
        String query = filterValueField.getText().trim();

        if ("All Orders".equals(filterType) || query.isEmpty()) {
            refreshOrderList(workOrderManager.getWorkOrders());
        } else if ("Unit ID".equals(filterType)) {
            refreshOrderList(workOrderManager.getWorkOrdersForUnit(query));
        } else if ("Assigned Staff ID".equals(filterType)) {
            refreshOrderList(workOrderManager.getWorkOrdersAssignedTo(query));
        } else if ("Order ID".equals(filterType)) {
            WorkOrder found = workOrderManager.findWorkOrder(query);
            refreshOrderList(found == null ? List.of() : List.of(found));
        }
    }

    private void handleCreateOrder() {
        if (workOrderManager == null) {
            JOptionPane.showMessageDialog(this, "No WorkOrderManager connected. Run the project and log in first.");
            return;
        }

        String unitId = unitIdField.getText().trim();
        String description = descriptionField.getText().trim();
        if (unitId.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both Unit ID and Description.",
                    "Missing Info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String type = (String) orderTypeDropdown.getSelectedItem();
        WorkOrder created;

        if ("Inspection".equals(type)) {
            double budget;
            try {
                budget = Double.parseDouble(budgetField.getText().trim());
                if (budget < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid non-negative budget amount.",
                        "Invalid Budget", JOptionPane.ERROR_MESSAGE);
                return;
            }
            created = workOrderManager.createInspection(unitId, description, budget);
        } else {
            created = workOrderManager.createWorkOrder(unitId, description);
        }

        unitIdField.setText("");
        descriptionField.setText("");
        budgetField.setText("0.00");

        JOptionPane.showMessageDialog(this, "Created: " + workOrderManager.describe(created).trim());
        refreshOrderList(workOrderManager.getWorkOrders());
    }

    private void handleBack() {
        if (parentMenu != null) {
            parentMenu.setVisible(true);
        }
        dispose();
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GUIWorkOrderManagerMenu().setVisible(true));
    }
}
