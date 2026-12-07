package realestate;


public class GUIAdminWorkOrdersForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private AdminUser admin;

    public GUIAdminWorkOrdersForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIAdminWorkOrdersForm(GuiContext context, javax.swing.JFrame parent, AdminUser admin) {
        this();
        this.context = context;
        this.parent = parent;
        this.admin = admin;
        refresh();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        dataScroll = new javax.swing.JScrollPane();
        dataArea = new javax.swing.JTextArea();
        unitLabel = new javax.swing.JLabel();
        unitField = new javax.swing.JTextField();
        budgetLabel = new javax.swing.JLabel();
        budgetField = new javax.swing.JTextField();
        descriptionLabel = new javax.swing.JLabel();
        descriptionField = new javax.swing.JTextField();
        createButton = new javax.swing.JButton();
        orderLabel = new javax.swing.JLabel();
        orderField = new javax.swing.JTextField();
        staffLabel = new javax.swing.JLabel();
        staffField = new javax.swing.JTextField();
        approveButton = new javax.swing.JButton();
        assignButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Manage work orders");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Work orders and maintenance staff");
        dataArea.setEditable(false);
        dataArea.setColumns(60);
        dataArea.setRows(10);
        dataScroll.setViewportView(dataArea);
        unitLabel.setText("Unit ID");
        budgetLabel.setText("Budget");
        descriptionLabel.setText("Description");
        createButton.setText("Create inspection");
        createButton.addActionListener(this::createButtonActionPerformed);
        orderLabel.setText("Work order ID");
        staffLabel.setText("Staff user ID");
        approveButton.setText("Approve");
        approveButton.addActionListener(this::approveButtonActionPerformed);
        assignButton.setText("Assign staff");
        assignButton.addActionListener(this::assignButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        statusLabel.setText(" ");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(dataScroll, 500, 500, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup().addComponent(unitLabel).addGap(8).addComponent(unitField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(budgetLabel).addGap(8).addComponent(budgetField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(descriptionLabel).addGap(8).addComponent(descriptionField, 70, 120, Short.MAX_VALUE))
                        .addComponent(createButton)
                        .addGroup(layout.createSequentialGroup().addComponent(orderLabel).addGap(8).addComponent(orderField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(staffLabel).addGap(8).addComponent(staffField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(approveButton).addGap(8).addComponent(assignButton).addGap(8).addComponent(backButton))
                        .addComponent(statusLabel)
                ).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20)
                .addComponent(titleLabel).addGap(8)
                .addComponent(dataScroll, 140, 180, Short.MAX_VALUE).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(unitLabel).addComponent(unitField).addComponent(budgetLabel).addComponent(budgetField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(descriptionLabel).addComponent(descriptionField)).addGap(8)
                .addComponent(createButton).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(orderLabel).addComponent(orderField).addComponent(staffLabel).addComponent(staffField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(approveButton).addComponent(assignButton).addComponent(backButton)).addGap(8)
                .addComponent(statusLabel).addGap(8)
                .addGap(12));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refresh() {
        StringBuilder text = new StringBuilder("Work orders:\n");
        for (WorkOrder order : context.workOrders.getWorkOrders()) {
            text.append(context.workOrders.describe(order)).append('\n');
        }
        text.append("\nMaintenance staff:\n");
        for (User user : context.users.getUsers()) {
            if (user instanceof MaintenanceStaff) {
                text.append(user.getUserId()).append(" | ").append(user.getName()).append(" | ")
                        .append(((MaintenanceStaff) user).getSpecialty()).append('\n');
            }
        }
        dataArea.setText(text.toString());
        dataArea.setCaretPosition(0);
    }

    private void saveChange(String message) {
        context.markUnsavedChanges();
        if (RoleMenuSupport.save(this, context)) statusLabel.setText(message);
        else statusLabel.setText("Changed in memory; save failed.");
        refresh();
    }

    private void createButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createButtonActionPerformed

        if (!RoleMenuSupport.connected(this, context)) return;
        String unit = unitField.getText().trim();
        String description = descriptionField.getText().trim();
        double budget;
        try {
            budget = Double.parseDouble(budgetField.getText().trim());
        } catch (NumberFormatException ex) {
            statusLabel.setText("Enter a valid budget.");
            return;
        }
        if (unit.isEmpty() || description.isEmpty() || !Double.isFinite(budget) || budget < 0) {
            statusLabel.setText("Enter a unit, description and non-negative budget.");
            return;
        }
        Unit existingUnit = context.properties.findUnit(unit);
        if (existingUnit == null) {
            statusLabel.setText("Unit not found. Enter an existing unit ID.");
            return;
        }
        WorkOrder order = context.workOrders.createInspection(existingUnit.getUnitId(), description, budget);
        saveChange("Inspection created: " + order.getOrderId());
    }//GEN-LAST:event_createButtonActionPerformed

    private void approveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_approveButtonActionPerformed

        if (!RoleMenuSupport.connected(this, context)) return;
        WorkOrder order = context.workOrders.findWorkOrder(orderField.getText().trim());
        if (!(order instanceof ManagerWorkOrder)) {
            statusLabel.setText("Work order not found.");
        } else if (!((ManagerWorkOrder) order).approveOrder(admin.getUserId())) {
            statusLabel.setText("That work order is already completed.");
        } else {
            saveChange("Work order approved.");
        }
    }//GEN-LAST:event_approveButtonActionPerformed

    private void assignButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignButtonActionPerformed

        if (!RoleMenuSupport.connected(this, context)) return;
        WorkOrder order = context.workOrders.findWorkOrder(orderField.getText().trim());
        User staff = context.users.findUserById(staffField.getText().trim());
        if (!(order instanceof ManagerWorkOrder)) {
            statusLabel.setText("Work order not found.");
        } else if (!(staff instanceof MaintenanceStaff)) {
            statusLabel.setText("Maintenance staff not found.");
        } else if (!((ManagerWorkOrder) order).assignContractor(staff.getUserId())) {
            statusLabel.setText("That work order is already completed.");
        } else {
            saveChange("Work order assigned to " + staff.getName() + ".");
        }
    }//GEN-LAST:event_assignButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
 closeForm(); }//GEN-LAST:event_backButtonActionPerformed
    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
 closeForm(); }//GEN-LAST:event_formWindowClosing
    private void closeForm() {
        if (parent != null) parent.setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton approveButton;
    private javax.swing.JButton assignButton;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField budgetField;
    private javax.swing.JLabel budgetLabel;
    private javax.swing.JButton createButton;
    private javax.swing.JScrollPane dataScroll;
    private javax.swing.JTextArea dataArea;
    private javax.swing.JTextField descriptionField;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JTextField orderField;
    private javax.swing.JLabel orderLabel;
    private javax.swing.JTextField staffField;
    private javax.swing.JLabel staffLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField unitField;
    private javax.swing.JLabel unitLabel;
    // End of variables declaration//GEN-END:variables
}
