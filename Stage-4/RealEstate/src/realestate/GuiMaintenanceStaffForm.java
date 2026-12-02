package realestate;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;

/**
 * GUI form for viewing or creating a MaintenanceStaff account.
 */
public class GuiMaintenanceStaffForm extends JFrame {

    private JFrame parentMenu;
    private MaintenanceStaff staff;

    // UI Components
    private JLabel headerLabel;
    private JTextField userIdField;
    private JTextField nameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JPasswordField passwordField;
    private JTextField specialtyField;
    private JButton saveBtn;

    /**
     * No-arg constructor for standalone previewing or creating a new MaintenanceStaff member.
     */
    public GuiMaintenanceStaffForm() {
        initComponents();
    }

    /**
     * Constructor to view an existing MaintenanceStaff profile and return to a parent menu.
     */
    public GuiMaintenanceStaffForm(MaintenanceStaff staff, JFrame parentMenu) {
        this();
        this.staff = Objects.requireNonNull(staff);
        this.parentMenu = parentMenu;
        loadStaffDetails();
    }

    private void initComponents() {
        setTitle("Maintenance Staff Profile");
        setSize(450, 380);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- HEADER ---
        headerLabel = new JLabel("Maintenance Staff Details", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.PLAIN, 24));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(headerLabel, BorderLayout.NORTH);

        // --- FORM FIELDS ---
        JPanel formPanel = new JPanel(new GridLayout(6, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));

        formPanel.add(new JLabel("User ID:"));
        userIdField = new JTextField();
        formPanel.add(userIdField);

        formPanel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        formPanel.add(nameField);

        formPanel.add(new JLabel("Email:"));
        emailField = new JTextField();
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone Number:"));
        phoneField = new JTextField();
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);

        formPanel.add(new JLabel("Specialty:"));
        specialtyField = new JTextField();
        formPanel.add(specialtyField);

        add(formPanel, BorderLayout.CENTER);

        // --- BUTTONS ---
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));

        saveBtn = new JButton("Create Staff");
        saveBtn.addActionListener(e -> handleCreateStaff());

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> handleBack());

        buttonPanel.add(saveBtn);
        buttonPanel.add(backBtn);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void loadStaffDetails() {
        headerLabel.setText("Profile: " + staff.getName());
        userIdField.setText(staff.getUserId());
        nameField.setText(staff.getName());
        emailField.setText(staff.getEmail());
        phoneField.setText(staff.getPhoneNumber());
        specialtyField.setText(staff.getSpecialty());

        // Lock fields in view-only mode
        userIdField.setEditable(false);
        nameField.setEditable(false);
        emailField.setEditable(false);
        phoneField.setEditable(false);
        passwordField.setEditable(false);
        specialtyField.setEditable(false);
        saveBtn.setVisible(false);
    }

    private void handleCreateStaff() {
        String userId = userIdField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        String specialty = specialtyField.getText().trim();

        if (userId.isEmpty() || name.isEmpty() || email.isEmpty() || password.isEmpty() || specialty.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all required fields.", "Missing Info", JOptionPane.WARNING_MESSAGE);
            return;
        }

        this.staff = new MaintenanceStaff(userId, name, email, phone, password, specialty);
        JOptionPane.showMessageDialog(this,
                "Created MaintenanceStaff: " + staff.getName() + " (" + staff.getSpecialty() + ")");
    }

    private void handleBack() {
        if (parentMenu != null) {
            parentMenu.setVisible(true);
        }
        dispose();
    }

    public MaintenanceStaff getStaff() {
        return staff;
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GuiMaintenanceStaffForm().setVisible(true));
    }
}
