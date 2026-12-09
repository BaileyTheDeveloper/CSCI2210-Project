package realestate;


public class GUIMaintenanceMenuForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;
    private UserSession session;
    private MaintenanceStaff staff;

    public GUIMaintenanceMenuForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIMaintenanceMenuForm(GuiContext context, GUILoginForm login, UserSession session, MaintenanceStaff staff) {
        this();
        this.context = context;
        this.login = login;
        this.session = session;
        this.staff = staff;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        assignedButton = new javax.swing.JButton();
        statusButton = new javax.swing.JButton();
        inspectionButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Maintenance Menu");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Maintenance Menu");
        assignedButton.setText("View my assigned work orders");
        assignedButton.addActionListener(this::assignedButtonActionPerformed);
        statusButton.setText("Update a work order's status");
        statusButton.addActionListener(this::statusButtonActionPerformed);
        inspectionButton.setText("Add checklist / notes to an inspection");
        inspectionButton.addActionListener(this::inspectionButtonActionPerformed);
        logoutButton.setText("Log out");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel).addComponent(assignedButton, 300, 300, Short.MAX_VALUE)
                        .addComponent(statusButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(inspectionButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(logoutButton, 0, 300, Short.MAX_VALUE)).addGap(30)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(25).addComponent(titleLabel).addGap(20)
                .addComponent(assignedButton).addGap(10).addComponent(statusButton).addGap(10)
                .addComponent(inspectionButton).addGap(10).addComponent(logoutButton).addGap(25));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void assignedButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignedButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIAssignedWorkOrdersForm(context, this, staff));
    }//GEN-LAST:event_assignedButtonActionPerformed

    private void statusButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statusButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIWorkOrderStatusForm(context, this, staff));
    }//GEN-LAST:event_statusButtonActionPerformed

    private void inspectionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inspectionButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIInspectionDetailsForm(context, this, staff));
    }//GEN-LAST:event_inspectionButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton assignedButton;
    private javax.swing.JButton inspectionButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton statusButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
