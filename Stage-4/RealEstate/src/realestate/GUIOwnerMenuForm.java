package realestate;


public class GUIOwnerMenuForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;
    private UserSession session;
    private Owner owner;

    public GUIOwnerMenuForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIOwnerMenuForm(GuiContext context, GUILoginForm login, UserSession session, Owner owner) {
        this();
        this.context = context;
        this.login = login;
        this.session = session;
        this.owner = owner;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        propertiesButton = new javax.swing.JButton();
        statementButton = new javax.swing.JButton();
        maintenanceButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Owner Menu");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Owner Menu");
        propertiesButton.setText("View my properties");
        propertiesButton.addActionListener(this::propertiesButtonActionPerformed);
        statementButton.setText("View financial statement");
        statementButton.addActionListener(this::statementButtonActionPerformed);
        maintenanceButton.setText("View maintenance on my properties");
        maintenanceButton.addActionListener(this::maintenanceButtonActionPerformed);
        logoutButton.setText("Log out");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel).addComponent(propertiesButton, 300, 300, Short.MAX_VALUE)
                        .addComponent(statementButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(maintenanceButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(logoutButton, 0, 300, Short.MAX_VALUE)).addGap(30)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(25).addComponent(titleLabel).addGap(20)
                .addComponent(propertiesButton).addGap(10).addComponent(statementButton).addGap(10)
                .addComponent(maintenanceButton).addGap(10).addComponent(logoutButton).addGap(25));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void propertiesButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_propertiesButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIOwnerPropertiesForm(context, this, owner));
    }//GEN-LAST:event_propertiesButtonActionPerformed

    private void statementButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_statementButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIOwnerStatementForm(context, this, owner));
    }//GEN-LAST:event_statementButtonActionPerformed

    private void maintenanceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_maintenanceButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIOwnerMaintenanceForm(context, this, owner));
    }//GEN-LAST:event_maintenanceButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton maintenanceButton;
    private javax.swing.JButton propertiesButton;
    private javax.swing.JButton statementButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
