package realestate;

public class GUIWorkOrderStatusForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private MaintenanceStaff user;

    public GUIWorkOrderStatusForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIWorkOrderStatusForm(GuiContext context, javax.swing.JFrame parent, MaintenanceStaff user) {
        this();
        this.context = context;
        this.parent = parent;
        this.user = user;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        orderIdLabel = new javax.swing.JLabel();
        orderIdField = new javax.swing.JTextField();
        newStatusLabel = new javax.swing.JLabel();
        statusField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        submitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Update work order status");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Update work order status");
        orderIdLabel.setText("Work order ID");
        newStatusLabel.setText("New status (IN_PROGRESS or COMPLETED)");
        statusLabel.setText(" ");
        submitButton.setText("Update status");
        submitButton.addActionListener(this::submitButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(orderIdLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(orderIdField, 0, 500, Short.MAX_VALUE)
                        .addComponent(newStatusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusField, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(submitButton)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(orderIdLabel).addGap(8).addComponent(orderIdField).addGap(8).addComponent(newStatusLabel).addGap(8).addComponent(statusField).addGap(8).addComponent(statusLabel).addGap(8).addComponent(submitButton).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        WorkOrder order = context.workOrders.findWorkOrder(orderIdField.getText().trim());
        if (order == null || !context.workOrders.getWorkOrdersAssignedTo(user.getUserId()).contains(order)) {
            statusLabel.setText("That work order is not assigned to you."); return;
        }
        String status = statusField.getText().trim().toUpperCase(java.util.Locale.ROOT);
        if (!status.equals("IN_PROGRESS") && !status.equals("COMPLETED")) {
            statusLabel.setText("Enter IN_PROGRESS or COMPLETED."); return;
        }
        order.updateStatus(status);
        context.markUnsavedChanges();
        if (RoleMenuSupport.save(this, context)) statusLabel.setText("Status updated.");
    }//GEN-LAST:event_submitButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        closeForm();
    }//GEN-LAST:event_backButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        closeForm();
    }//GEN-LAST:event_formWindowClosing

    private void closeForm() {
        if (parent != null) parent.setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JTextField orderIdField;
    private javax.swing.JLabel orderIdLabel;
    private javax.swing.JTextField statusField;
    private javax.swing.JLabel newStatusLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
