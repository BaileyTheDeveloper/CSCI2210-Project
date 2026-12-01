package realestate;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Objects;

/**
 * GUI form for creating, viewing, or updating a WorkOrder.
 */
public class GUIWorkOrderForm extends JFrame {

    private JFrame parentMenu;
    private WorkOrder workOrder;

    // UI Components
    private JLabel headerLabel;
    private JTextField orderIdField;
    private JTextField unitIdField;
    private JTextArea descriptionArea;
    private JComboBox<String> statusDropdown;
    private JTextField dateCreatedField;
    private JButton actionBtn;

    /**
     * No-arg constructor for standalone previewing or creating a new WorkOrder.
     */
    public GUIWorkOrderForm() {
        initComponents();
    }

    /**
     * Constructor to view and update an existing WorkOrder and return to a parent menu.
     */
    public GUIWorkOrderForm(WorkOrder workOrder, JFrame parentMenu) {
        this();
        this.workOrder = Objects.requireNonNull(workOrder);
        this.parentMenu = parentMenu;
        loadWorkOrderDetails();
    }

    private void initComponents() {
        setTitle("Work Order Details");
        setSize(480, 420);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- HEADER ---
        headerLabel = new JLabel("Create Work Order", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(headerLabel, BorderLayout.NORTH);

        // --- FORM FIELDS ---
        JPanel formPanel = new JPanel(new BorderLayout(8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        JPanel fieldsGrid = new JPanel(new GridLayout(4, 2, 8, 8));

        fieldsGrid.add(new JLabel("Order ID:"));
        orderIdField = new JTextField();
        fieldsGrid.add(orderIdField);

        fieldsGrid.add(new JLabel("Unit ID:"));
        unitIdField = new JTextField();
        fieldsGrid.add(unitIdField);

        fieldsGrid.add(new JLabel("Status:"));
        statusDropdown = new JComboBox<>(new String[]{"PENDING", "IN_PROGRESS", "COMPLETED"});
        statusDropdown.setEnabled(false); // New work orders default to PENDING
        fieldsGrid.add(statusDropdown);

        fieldsGrid.add(new JLabel("Date Created:"));
        dateCreatedField = new JTextField("Auto-generated upon creation");
        dateCreatedField.setEditable(false);
        fieldsGrid.add(dateCreatedField);

        formPanel.add(fieldsGrid, BorderLayout.NORTH);

        JPanel descPanel = new JPanel(new BorderLayout(5, 5));
        descPanel.add(new JLabel("Description:"), BorderLayout.NORTH);
        descriptionArea = new JTextArea(4, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        descPanel.add(new JScrollPane(descriptionArea), BorderLayout.CENTER);

        formPanel.add(descPanel, BorderLayout.CENTER);
        add(formPanel, BorderLayout.CENTER);

        // --- BUTTONS ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        actionBtn = new JButton("Create Work Order");
        actionBtn.addActionListener(e -> handleSaveOrUpdate());

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> handleBack());

        buttonPanel.add(actionBtn);
        buttonPanel.add(backBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadWorkOrderDetails() {
        headerLabel.setText("Work Order: " + workOrder.getOrderId());
        orderIdField.setText(workOrder.getOrderId());
        unitIdField.setText(workOrder.getUnitId());
        descriptionArea.setText(workOrder.getDescription());
        statusDropdown.setSelectedItem(workOrder.getStatus());

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        dateCreatedField.setText(sdf.format(workOrder.getDateCreated()));

        // Lock core creation fields, allow status updates
        orderIdField.setEditable(false);
        unitIdField.setEditable(false);
        descriptionArea.setEditable(false);
        statusDropdown.setEnabled(true);
        actionBtn.setText("Update Status");
    }

    private void handleSaveOrUpdate() {
        if (workOrder == null) {
            // Create mode
            String orderId = orderIdField.getText().trim();
            String unitId = unitIdField.getText().trim();
            String description = descriptionArea.getText().trim();

            if (orderId.isEmpty() || unitId.isEmpty() || description.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in Order ID, Unit ID, and Description.",
                        "Missing Info", JOptionPane.WARNING_MESSAGE);
                return;
            }

            this.workOrder = new WorkOrder(orderId, unitId, description);
            JOptionPane.showMessageDialog(this,
                    "Created WorkOrder " + workOrder.getOrderId() + " (Status: " + workOrder.getStatus() + ")");
            loadWorkOrderDetails();
        } else {
            // Update mode
            String newStatus = (String) statusDropdown.getSelectedItem();
            workOrder.updateStatus(newStatus);
            JOptionPane.showMessageDialog(this,
                    "WorkOrder " + workOrder.getOrderId() + " updated to " + workOrder.getStatus() + ".");
        }
    }

    private void handleBack() {
        if (parentMenu != null) {
            parentMenu.setVisible(true);
        }
        dispose();
    }

    public WorkOrder getWorkOrder() {
        return workOrder;
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GUIWorkOrderForm().setVisible(true));
    }
}
