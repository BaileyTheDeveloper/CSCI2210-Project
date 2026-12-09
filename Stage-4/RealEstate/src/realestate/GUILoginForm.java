package realestate;

import java.util.Arrays;
import java.io.UncheckedIOException;

/** Login window; use RealEstate to connect it to the CSV data. */
public class GUILoginForm extends javax.swing.JFrame {
    private GuiContext context;

    public GUILoginForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUILoginForm(GuiContext context) {
        this();
        this.context = context;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        passwordLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        loginButton = new javax.swing.JButton();
        registerButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Real Estate - Sign in");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        titleLabel.setText("Sign in");

        emailLabel.setText("Email");

        passwordLabel.setText("Password");

        loginButton.setText("Sign in");
        loginButton.addActionListener(this::loginButtonActionPerformed);

        registerButton.setText("Register as applicant");
        registerButton.addActionListener(this::registerButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailLabel)
                            .addComponent(passwordLabel))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailField, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                            .addComponent(passwordField)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(loginButton)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(registerButton)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(titleLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(emailLabel)
                    .addComponent(emailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(passwordLabel)
                    .addComponent(passwordField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(loginButton)
                    .addComponent(registerButton))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loginButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginButtonActionPerformed
        if (context == null) {
            GUIMessageDialog.show(this, "Not connected", "Run RealEstate to connect the application.");
            return;
        }
        char[] password = passwordField.getPassword();
        try {
            UserSession session = context.login.executeLogin(emailField.getText().trim(), new String(password));
            if (session == null) {
                GUIMessageDialog.show(this, "Sign in failed", "Invalid email or password.");
                return;
            }
            User user = context.users.findUserById(session.getUserId());
            passwordField.setText("");
            if (user instanceof AdminUser) {
                new GUIAdminMenuForm(context, this, session, (AdminUser) user).setVisible(true);
            } else if (user instanceof Applicant) {
                new GUIApplicantMenuForm(context, this, session, (Applicant) user).setVisible(true);
            } else if (user instanceof Tenant) {
                new GUITenantMenuForm(context, this, session, (Tenant) user).setVisible(true);
            } else if (user instanceof Owner) {
                new GUIOwnerMenuForm(context, this, session, (Owner) user).setVisible(true);
            } else if (user instanceof MaintenanceStaff) {
                new GUIMaintenanceMenuForm(context, this, session, (MaintenanceStaff) user).setVisible(true);
            } else {
                context.sessions.terminateSession(session.getSessionId());
                GUIMessageDialog.show(this, "Unsupported account", "No menu is available for this account type.");
                return;
            }
            setVisible(false);
        } finally {
            Arrays.fill(password, '\0');
        }
    }//GEN-LAST:event_loginButtonActionPerformed

    private void registerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerButtonActionPerformed
        if (context == null) {
            GUIMessageDialog.show(this, "Not connected", "Run RealEstate to connect the application.");
            return;
        }
        new GUIRegistrationForm(context, this).setVisible(true);
        setVisible(false);
    }//GEN-LAST:event_registerButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        if (context != null && context.hasUnsavedChanges()) {
            try {
                context.save();
            } catch (UncheckedIOException ex) {
                GUIMessageDialog.show(this, "Save failed", "Changes could not be saved: " + ex.getMessage());
                return;
            }
        }
        dispose();
    }//GEN-LAST:event_formWindowClosing

    void registrationComplete(String email) {
        emailField.setText(email);
        passwordField.setText("");
        setVisible(true);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JButton loginButton;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JButton registerButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
