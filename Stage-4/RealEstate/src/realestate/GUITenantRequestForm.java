package realestate;

public class GUITenantRequestForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private Tenant user;

    public GUITenantRequestForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUITenantRequestForm(GuiContext context, javax.swing.JFrame parent, Tenant user) {
        this();
        this.context = context;
        this.parent = parent;
        this.user = user;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        descriptionLabel = new javax.swing.JLabel();
        descriptionField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        submitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Request maintenance");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Request maintenance");
        descriptionLabel.setText("Describe the problem");
        statusLabel.setText(" ");
        submitButton.setText("Submit request");
        submitButton.addActionListener(this::submitButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(descriptionLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(descriptionField, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(submitButton)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(descriptionLabel).addGap(8).addComponent(descriptionField).addGap(8).addComponent(statusLabel).addGap(8).addComponent(submitButton).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        if (user.getCurrentUnit() == null) { statusLabel.setText("You are not assigned to a unit."); return; }
        String description = descriptionField.getText().trim();
        if (description.isEmpty()) { statusLabel.setText("A description is required."); return; }
        WorkOrder order = context.workOrders.createWorkOrder(user.getCurrentUnit().getUnitId(), description);
        context.markUnsavedChanges();
        submitButton.setEnabled(false);
        if (RoleMenuSupport.save(this, context)) {
            statusLabel.setText("Maintenance request created: " + order.getOrderId());
        }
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
    private javax.swing.JTextField descriptionField;
    private javax.swing.JLabel descriptionLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
