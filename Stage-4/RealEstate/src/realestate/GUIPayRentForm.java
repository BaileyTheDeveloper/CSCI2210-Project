package realestate;

public class GUIPayRentForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private Tenant user;

    public GUIPayRentForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIPayRentForm(GuiContext context, javax.swing.JFrame parent, Tenant user) {
        this();
        this.context = context;
        this.parent = parent;
        this.user = user;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        methodLabel = new javax.swing.JLabel();
        methodField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        submitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Pay rent");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Pay rent");
        methodLabel.setText("Payment method (CREDIT_CARD, BANK_TRANSFER, CHECK)");
        statusLabel.setText(" ");
        submitButton.setText("Record payment");
        submitButton.addActionListener(this::submitButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(methodLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(methodField, 0, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel, 0, 500, Short.MAX_VALUE)
                        .addComponent(submitButton)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(methodLabel).addGap(8).addComponent(methodField).addGap(8).addComponent(statusLabel).addGap(8).addComponent(submitButton).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void submitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_submitButtonActionPerformed
        if (!RoleMenuSupport.connected(this, context)) return;
        Lease lease = context.leases.findLeaseByTenantId(user.getTenantId());
        if (lease == null) { statusLabel.setText("You do not have a lease."); return; }
        String method = methodField.getText().trim().toUpperCase(java.util.Locale.ROOT);
        if (method.isEmpty()) { statusLabel.setText("Enter a payment method."); return; }
        if (!method.equals("CREDIT_CARD") && !method.equals("BANK_TRANSFER") && !method.equals("CHECK")) {
            statusLabel.setText("Enter CREDIT_CARD, BANK_TRANSFER or CHECK.");
            return;
        }
        Payment payment = context.leases.recordRentPayment(lease, method);
        context.markUnsavedChanges();
        submitButton.setEnabled(false);
        if (RoleMenuSupport.save(this, context)) {
            statusLabel.setText("Payment recorded: " + payment.getTransactionReference());
        }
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
    private javax.swing.JTextField methodField;
    private javax.swing.JLabel methodLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JButton submitButton;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
