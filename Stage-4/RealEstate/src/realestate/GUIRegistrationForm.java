package realestate;

import java.io.UncheckedIOException;
import java.util.Arrays;

/** Applicant registration window. */
public class GUIRegistrationForm extends javax.swing.JFrame {
    private GuiContext context;
    private GUILoginForm login;

    public GUIRegistrationForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIRegistrationForm(GuiContext context, GUILoginForm login) {
        this();
        this.context = context;
        this.login = login;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        nameLabel = new javax.swing.JLabel();
        emailLabel = new javax.swing.JLabel();
        phoneLabel = new javax.swing.JLabel();
        passwordLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        emailField = new javax.swing.JTextField();
        phoneField = new javax.swing.JTextField();
        passwordField = new javax.swing.JPasswordField();
        registerButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Applicant registration");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });
        titleLabel.setText("Register as an applicant");
        nameLabel.setText("Name");
        emailLabel.setText("Email");
        phoneLabel.setText("Phone");
        passwordLabel.setText("Password");
        registerButton.setText("Register");
        registerButton.addActionListener(this::registerButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addComponent(titleLabel)
                .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup().addComponent(nameLabel).addComponent(emailLabel)
                                .addComponent(phoneLabel).addComponent(passwordLabel))
                        .addGroup(layout.createParallelGroup().addComponent(nameField, 250, 250, Short.MAX_VALUE)
                                .addComponent(emailField).addComponent(phoneField).addComponent(passwordField)))
                .addGroup(layout.createSequentialGroup().addComponent(registerButton).addComponent(backButton)));
        layout.setVerticalGroup(layout.createSequentialGroup().addComponent(titleLabel)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(nameLabel).addComponent(nameField))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(emailLabel).addComponent(emailField))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(phoneLabel).addComponent(phoneField))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(passwordLabel).addComponent(passwordField))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(registerButton).addComponent(backButton)));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void registerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_registerButtonActionPerformed
        if (context == null || login == null) {
            GUIMessageDialog.show(this, "Not connected", "Run RealEstate to connect the application.");
            return;
        }
        char[] password = passwordField.getPassword();
        try {
            String email = emailField.getText().trim();
            if (!context.registration.registerApplicant(nameField.getText().trim(), email,
                    phoneField.getText().trim(), new String(password))) {
                GUIMessageDialog.show(this, "Registration failed", "Complete all fields and use an unused email.");
                return;
            }
            context.markUnsavedChanges();
            try {
                context.save();
            } catch (UncheckedIOException ex) {
                GUIMessageDialog.show(this, "Save failed", "The account was created in memory but could not be saved: "
                        + ex.getMessage() + "\nSaving will be retried on logout.");
            }
            login.registrationComplete(email);
            dispose();
        } finally {
            Arrays.fill(password, '\0');
        }
    }//GEN-LAST:event_registerButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
        closeForm();
    }//GEN-LAST:event_backButtonActionPerformed

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        closeForm();
    }//GEN-LAST:event_formWindowClosing

    private void closeForm() {
        if (login != null) {
            login.setVisible(true);
        }
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JButton registerButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
