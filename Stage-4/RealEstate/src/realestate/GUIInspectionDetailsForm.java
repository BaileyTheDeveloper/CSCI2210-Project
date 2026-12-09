package realestate;

public class GUIInspectionDetailsForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private MaintenanceStaff user;

    public GUIInspectionDetailsForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIInspectionDetailsForm(GuiContext context, javax.swing.JFrame parent, MaintenanceStaff user) {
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
        notesLabel = new javax.swing.JLabel();
        notesField = new javax.swing.JTextField();
        itemLabel = new javax.swing.JLabel();
        itemField = new javax.swing.JTextField();
        passedLabel = new javax.swing.JLabel();
        passedField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        submitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Update inspection");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Update inspection");
        orderIdLabel.setText("Inspection work order ID");
        notesLabel.setText("Inspector notes (blank to keep)");
        itemLabel.setText("Checklist item (blank to skip)");
        passedLabel.setText("Passed (true or false)");
        statusLabel.setText(" ");
        submitButton.setText("Save inspection");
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
                        .addComponent(notesLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(notesField, 0, 500, Short.MAX_VALUE)
                        .addComponent(itemLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(itemField, 0, 500, Short.MAX_VALUE)
                        .addComponent(passedLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(passedField, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(submitButton)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(orderIdLabel).addGap(8).addComponent(orderIdField).addGap(8).addComponent(notesLabel).addGap(8).addComponent(notesField).addGap(8).addComponent(itemLabel).addGap(8).addComponent(itemField).addGap(8).addComponent(passedLabel).addGap(8).addComponent(passedField).addGap(8).addComponent(statusLabel).addGap(8).addComponent(submitButton).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        WorkOrder order = context.workOrders.findWorkOrder(orderIdField.getText().trim());
        if (!(order instanceof Inspection)
                || !context.workOrders.getWorkOrdersAssignedTo(user.getUserId()).contains(order)) {
            statusLabel.setText("That inspection is not assigned to you."); return;
        }
        String notes = notesField.getText().trim();
        String item = itemField.getText().trim();
        String passed = passedField.getText().trim();
        if (notes.isEmpty() && item.isEmpty()) { statusLabel.setText("Enter notes or a checklist item."); return; }
        if (!item.isEmpty() && !passed.equalsIgnoreCase("true") && !passed.equalsIgnoreCase("false")) {
            statusLabel.setText("Enter true or false for the checklist result."); return;
        }
        Inspection inspection = (Inspection) order;
        if (!notes.isEmpty()) inspection.setInspectorNotes(notes);
        if (!item.isEmpty()) inspection.addChecklistItem(item, Boolean.parseBoolean(passed));
        context.markUnsavedChanges();
        if (RoleMenuSupport.save(this, context)) statusLabel.setText("Inspection updated.");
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
    private javax.swing.JTextField itemField;
    private javax.swing.JLabel itemLabel;
    private javax.swing.JTextField notesField;
    private javax.swing.JLabel notesLabel;
    private javax.swing.JTextField orderIdField;
    private javax.swing.JLabel orderIdLabel;
    private javax.swing.JTextField passedField;
    private javax.swing.JLabel passedLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
