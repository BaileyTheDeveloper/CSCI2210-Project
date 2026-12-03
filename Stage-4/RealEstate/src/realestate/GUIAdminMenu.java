package realestate;

/**
 * Admin menu form. The individual admin screens can be connected here.
 */
public class GUIAdminMenu extends javax.swing.JFrame {

    private GUISession session;
    private GUILogInForm loginForm;

    public GUIAdminMenu() {
        initComponents();
    }

    public GUIAdminMenu(GUISession session, GUILogInForm loginForm) {
        this();
        this.session = java.util.Objects.requireNonNull(session);
        this.loginForm = java.util.Objects.requireNonNull(loginForm);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        AdminLabel = new javax.swing.JLabel();
        PropertiesBtn = new javax.swing.JButton();
        AccountsBtn = new javax.swing.JButton();
        ApplicationsBtn = new javax.swing.JButton();
        WorkOrdersBtn = new javax.swing.JButton();
        ReportBtn = new javax.swing.JButton();
        LogoutBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Admin Menu");

        AdminLabel.setFont(new java.awt.Font("Arial", 0, 36)); // NOI18N
        AdminLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        AdminLabel.setText("Admin Menu");

        PropertiesBtn.setText("Manage properties & units");
        PropertiesBtn.addActionListener(this::PropertiesBtnActionPerformed);

        AccountsBtn.setText("Manage user accounts");
        AccountsBtn.addActionListener(this::AdminOptionActionPerformed);

        ApplicationsBtn.setText("Review applications");
        ApplicationsBtn.addActionListener(this::AdminOptionActionPerformed);

        WorkOrdersBtn.setText("Manage work orders");
        WorkOrdersBtn.addActionListener(this::AdminOptionActionPerformed);

        ReportBtn.setText("View financial report");
        ReportBtn.addActionListener(this::AdminOptionActionPerformed);

        LogoutBtn.setText("Log out");
        LogoutBtn.addActionListener(this::LogoutBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(AdminLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE)
                    .addComponent(PropertiesBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(AccountsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ApplicationsBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(WorkOrdersBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ReportBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(LogoutBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(60, 60, 60))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(AdminLabel)
                .addGap(25, 25, 25)
                .addComponent(PropertiesBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AccountsBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ApplicationsBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(WorkOrdersBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ReportBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(LogoutBtn)
                .addGap(35, 35, 35))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AdminOptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdminOptionActionPerformed
        if (evt.getSource() == AccountsBtn) {
            if (session == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "No session is connected. Run the project and log in first.");
                return;
            }
            try {
                new GUIUserMenu(session.users(), this).setVisible(true);
                setVisible(false);
            } catch (IllegalStateException ex) {
                javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "User management",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
            return;
        }
        javax.swing.JOptionPane.showMessageDialog(this,
                evt.getActionCommand() + " is not connected yet.");
    }//GEN-LAST:event_AdminOptionActionPerformed

    private void PropertiesBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PropertiesBtnActionPerformed
        if (session == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No session is connected. Run the project and log in first.");
            return;
        }
        try {
            new GUIPropertyMenu(session.properties(), this).setVisible(true);
            setVisible(false);
        } catch (IllegalStateException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "Property management",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_PropertiesBtnActionPerformed

    private void LogoutBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LogoutBtnActionPerformed
        if (session == null || loginForm == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No session is connected. Run the project and log in first.");
        } else if (!session.logout()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Could not log out: no active session.");
        } else {
            loginForm.setVisible(true);
            dispose();
        }
    }//GEN-LAST:event_LogoutBtnActionPerformed

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GUIAdminMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AccountsBtn;
    private javax.swing.JLabel AdminLabel;
    private javax.swing.JButton ApplicationsBtn;
    private javax.swing.JButton LogoutBtn;
    private javax.swing.JButton PropertiesBtn;
    private javax.swing.JButton ReportBtn;
    private javax.swing.JButton WorkOrdersBtn;
    // End of variables declaration//GEN-END:variables
}
