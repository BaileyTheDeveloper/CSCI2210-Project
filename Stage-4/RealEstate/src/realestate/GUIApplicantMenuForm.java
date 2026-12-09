package realestate;


public class GUIApplicantMenuForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;
    private UserSession session;
    private Applicant applicant;

    public GUIApplicantMenuForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIApplicantMenuForm(GuiContext context, GUILoginForm login, UserSession session, Applicant applicant) {
        this();
        this.context = context;
        this.login = login;
        this.session = session;
        this.applicant = applicant;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        browseButton = new javax.swing.JButton();
        applyButton = new javax.swing.JButton();
        applicationsButton = new javax.swing.JButton();
        logoutButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Applicant Menu");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Applicant Menu");
        browseButton.setText("Browse vacant units");
        browseButton.addActionListener(this::browseButtonActionPerformed);
        applyButton.setText("Apply for a unit");
        applyButton.addActionListener(this::applyButtonActionPerformed);
        applicationsButton.setText("View my applications");
        applicationsButton.addActionListener(this::applicationsButtonActionPerformed);
        logoutButton.setText("Log out");
        logoutButton.addActionListener(this::logoutButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(30).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel).addComponent(browseButton, 300, 300, Short.MAX_VALUE)
                        .addComponent(applyButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(applicationsButton, 0, 300, Short.MAX_VALUE)
                        .addComponent(logoutButton, 0, 300, Short.MAX_VALUE)).addGap(30)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(25).addComponent(titleLabel).addGap(20)
                .addComponent(browseButton).addGap(10).addComponent(applyButton).addGap(10)
                .addComponent(applicationsButton).addGap(10).addComponent(logoutButton).addGap(25));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void browseButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_browseButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIVacantUnitsForm(context, this, applicant));
    }//GEN-LAST:event_browseButtonActionPerformed

    private void applyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_applyButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIApplyUnitForm(context, this, applicant));
    }//GEN-LAST:event_applyButtonActionPerformed

    private void applicationsButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_applicationsButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        RoleMenuSupport.open(this, new GUIApplicantApplicationsForm(context, this, applicant));
    }//GEN-LAST:event_applicationsButtonActionPerformed

    private void logoutButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_logoutButtonActionPerformed
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_logoutButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        RoleMenuSupport.close(this, context, login, session);
    }//GEN-LAST:event_formWindowClosing

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton applicationsButton;
    private javax.swing.JButton applyButton;
    private javax.swing.JButton browseButton;
    private javax.swing.JButton logoutButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
