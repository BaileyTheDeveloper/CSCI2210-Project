package realestate;

import java.io.UncheckedIOException;

/** Administrator navigation for the separate GUI test. */
public class GUIAdminMenuForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;
    private UserSession session;
    private AdminUser admin;

    public GUIAdminMenuForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIAdminMenuForm(GuiContext context, GUILoginForm login, UserSession session, AdminUser admin) {
        this();
        this.context = context;
        this.login = login;
        this.session = session;
        this.admin = admin;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        propertiesButton = new javax.swing.JButton();
        accountsButton = new javax.swing.JButton();
        applicationsButton = new javax.swing.JButton();
        workOrdersButton = new javax.swing.JButton();
        reportButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Admin Menu");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        titleLabel.setFont(new java.awt.Font("Arial", 0, 30));
        titleLabel.setText("Admin Menu");
        propertiesButton.setText("Manage properties and units");
        propertiesButton.addActionListener(this::propertiesButtonActionPerformed);
        accountsButton.setText("Manage user accounts");
        accountsButton.addActionListener(this::accountsButtonActionPerformed);
        applicationsButton.setText("Review applications");
        applicationsButton.addActionListener(this::applicationsButtonActionPerformed);
        workOrdersButton.setText("Manage work orders");
        workOrdersButton.addActionListener(this::workOrdersButtonActionPerformed);
        reportButton.setText("View financial report");
        reportButton.addActionListener(this::reportButtonActionPerformed);
        logoutButton.setText("Log out");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup().addGap(30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(titleLabel)
                                .addComponent(propertiesButton, javax.swing.GroupLayout.DEFAULT_SIZE, 350, Short.MAX_VALUE)
                                .addComponent(accountsButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(applicationsButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(workOrdersButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(reportButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(logoutButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(30)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(25).addComponent(titleLabel)
                .addGap(20).addComponent(propertiesButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(accountsButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(applicationsButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(workOrdersButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(reportButton)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(logoutButton)
                .addGap(25));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void propertiesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_propertiesButtonActionPerformed
        if (connected()) RoleMenuSupport.open(this, new GUIPropertyManagementForm(context, this));
    }//GEN-LAST:event_propertiesButtonActionPerformed

    private void applicationsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_applicationsButtonActionPerformed
        if (connected()) RoleMenuSupport.open(this, new GUIApplicationReviewForm(context, this, admin));
    }//GEN-LAST:event_applicationsButtonActionPerformed

    private boolean connected() {
        if (context == null || session == null || admin == null) {
            GUIMessageDialog.show(this, "Not connected", "Run RealEstate and sign in first.");
            return false;
        }
        return true;
    }

    private void accountsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_accountsButtonActionPerformed
        if (connected()) RoleMenuSupport.open(this, new GUIAdminAccountsForm(context, this, admin));
    }//GEN-LAST:event_accountsButtonActionPerformed

    private void workOrdersButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_workOrdersButtonActionPerformed
        if (connected()) RoleMenuSupport.open(this, new GUIAdminWorkOrdersForm(context, this, admin));
    }//GEN-LAST:event_workOrdersButtonActionPerformed

    private void reportButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportButtonActionPerformed
        if (connected()) RoleMenuSupport.open(this, new GUIAdminFinancialReportForm(context, this));
    }//GEN-LAST:event_reportButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        closeForm();
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        closeForm();
    }//GEN-LAST:event_formWindowClosing

    private void closeForm() {
        if (context != null && context.hasUnsavedChanges()) {
            try {
                context.save();
            } catch (UncheckedIOException ex) {
                GUIMessageDialog.show(this, "Save failed", "Changes could not be saved: " + ex.getMessage());
                return;
            }
        }
        if (context != null && session != null && !context.sessions.terminateSession(session.getSessionId())) {
            GUIMessageDialog.show(this, "Session error", "The session could not be closed.");
            return;
        }
        if (login != null) {
            login.setVisible(true);
        }
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton accountsButton;
    private javax.swing.JButton applicationsButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton propertiesButton;
    private javax.swing.JButton reportButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JButton workOrdersButton;
    // End of variables declaration//GEN-END:variables
}
