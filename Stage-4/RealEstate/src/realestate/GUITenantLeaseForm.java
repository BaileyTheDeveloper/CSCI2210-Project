package realestate;

public class GUITenantLeaseForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private Tenant user;

    public GUITenantLeaseForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUITenantLeaseForm(GuiContext context, javax.swing.JFrame parent, Tenant user) {
        this();
        this.context = context;
        this.parent = parent;
        this.user = user;
        loadData();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        dataScroll = new javax.swing.JScrollPane();
        dataArea = new javax.swing.JTextArea();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("My lease");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("My lease");
        dataArea.setEditable(false);
        dataArea.setColumns(60);
        dataArea.setRows(16);
        dataScroll.setViewportView(dataArea);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(dataScroll, 500, 500, Short.MAX_VALUE)
                        .addComponent(backButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8).addComponent(dataScroll, 200, 200, Short.MAX_VALUE).addGap(8).addComponent(backButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loadData() {
        Lease lease = context.leases.findLeaseByTenantId(user.getTenantId());
        if (lease == null) { dataArea.setText("You do not have a lease."); return; }
        StringBuilder text = new StringBuilder(String.format("Lease %s | Unit %s | Rent $%.2f | Status: %s%n",
                lease.getLeaseId(), lease.getUnitId(), lease.getMonthlyRent(), user.getLeaseStatus()));
        for (Payment payment : context.leases.getPaymentsForLease(lease.getLeaseId()))
            text.append(String.format("Paid $%.2f on %s (%s)%n", payment.getAmountDue(), payment.getPaymentDate(), payment.getTransactionReference()));
        dataArea.setText(text.toString());
        dataArea.setCaretPosition(0);
    }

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
    private javax.swing.JTextArea dataArea;
    private javax.swing.JScrollPane dataScroll;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
