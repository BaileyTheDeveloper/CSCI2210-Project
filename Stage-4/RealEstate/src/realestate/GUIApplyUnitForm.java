package realestate;

public class GUIApplyUnitForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private Applicant user;

    public GUIApplyUnitForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIApplyUnitForm(GuiContext context, javax.swing.JFrame parent, Applicant user) {
        this();
        this.context = context;
        this.parent = parent;
        this.user = user;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        unitIdLabel = new javax.swing.JLabel();
        unitIdField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        submitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Apply for a unit");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Apply for a unit");
        unitIdLabel.setText("Unit ID");
        statusLabel.setText(" ");
        submitButton.setText("Submit application");
        submitButton.addActionListener(this::submitButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(unitIdLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(unitIdField, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(submitButton)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(unitIdLabel).addGap(8).addComponent(unitIdField).addGap(8).addComponent(statusLabel).addGap(8).addComponent(submitButton).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        Unit unit = context.properties.findUnit(unitIdField.getText().trim());
        if (unit == null || !unit.isVacant()) { statusLabel.setText("That unit does not exist or is not vacant."); return; }
        String id = "APP-" + user.getUserId() + "-" + unit.getUnitId();
        if (context.applications.getApplication(id) != null) { statusLabel.setText("You have already applied for that unit."); return; }
        context.applications.submitApplication(user.getUserId(), unit.getUnitId()).submitApplication();
        user.setStatus("Applied");
        context.markUnsavedChanges();
        if (RoleMenuSupport.save(this, context)) statusLabel.setText("Application submitted: " + id);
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
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField unitIdField;
    private javax.swing.JLabel unitIdLabel;
    // End of variables declaration//GEN-END:variables
}
