package realestate;


public class GUITenantMenuForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;
    private UserSession session;
    private Tenant tenant;

    public GUITenantMenuForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUITenantMenuForm(GuiContext context, GUILoginForm login, UserSession session, Tenant tenant) {
        this();
        this.context = context;
        this.login = login;
        this.session = session;
        this.tenant = tenant;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        leaseButton = new javax.swing.JButton();
        rentButton = new javax.swing.JButton();
        requestButton = new javax.swing.JButton();
        requestsButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Tenant Menu");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Tenant Menu");
        leaseButton.setText("View my lease");
        leaseButton.addActionListener(this::leaseButtonActionPerformed);
        rentButton.setText("Pay rent");
        rentButton.addActionListener(this::rentButtonActionPerformed);
        requestButton.setText("Request maintenance");
        requestButton.addActionListener(this::requestButtonActionPerformed);
        requestsButton.setText("View maintenance requests for my unit");
        requestsButton.addActionListener(this::requestsButtonActionPerformed);
        logoutButton.setText("Log out");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel).addComponent(leaseButton, 300, 300, Short.MAX_VALUE)
                        .addComponent(rentButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(requestButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(requestsButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(logoutButton, 0, 300, Short.MAX_VALUE)).addGap(30)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(25).addComponent(titleLabel).addGap(20)
                .addComponent(leaseButton).addGap(10).addComponent(rentButton).addGap(10)
                .addComponent(requestButton).addGap(10).addComponent(requestsButton).addGap(10)
                .addComponent(logoutButton).addGap(25));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void leaseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_leaseButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUITenantLeaseForm(context, this, tenant));
    }//GEN-LAST:event_leaseButtonActionPerformed

    private void rentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rentButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIPayRentForm(context, this, tenant));
    }//GEN-LAST:event_rentButtonActionPerformed

    private void requestButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_requestButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUITenantRequestForm(context, this, tenant));
    }//GEN-LAST:event_requestButtonActionPerformed

    private void requestsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_requestsButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUITenantRequestsForm(context, this, tenant));
    }//GEN-LAST:event_requestsButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton leaseButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JButton rentButton;
    private javax.swing.JButton requestButton;
    private javax.swing.JButton requestsButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
