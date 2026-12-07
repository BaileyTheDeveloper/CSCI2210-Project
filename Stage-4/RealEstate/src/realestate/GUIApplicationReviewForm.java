package realestate;

import javax.swing.table.DefaultTableModel;

public class GUIApplicationReviewForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private AdminUser admin;

    public GUIApplicationReviewForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIApplicationReviewForm(GuiContext context, javax.swing.JFrame parent, AdminUser admin) {
        this();
        this.context = context;
        this.parent = parent;
        this.admin = admin;
        refresh();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        dataScroll = new javax.swing.JScrollPane();
        dataTable = new javax.swing.JTable();
        statusLabel = new javax.swing.JLabel();
        approveButton = new javax.swing.JButton();
        denyButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Review applications");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Applications awaiting review");
        dataScroll.setViewportView(dataTable);
        statusLabel.setText(" ");
        approveButton.setText("Approve");
        approveButton.addActionListener(this::approveButtonActionPerformed);
        denyButton.setText("Deny");
        denyButton.addActionListener(this::denyButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel).addComponent(dataScroll, 500, 500, Short.MAX_VALUE)
                        .addComponent(statusLabel)
                        .addGroup(layout.createSequentialGroup().addComponent(approveButton).addGap(8)
                                .addComponent(denyButton).addGap(8).addComponent(backButton))).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(titleLabel).addGap(8)
                .addComponent(dataScroll, 180, 180, Short.MAX_VALUE).addGap(8).addComponent(statusLabel).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(approveButton).addComponent(denyButton).addComponent(backButton)).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refresh() {
        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Application ID", "Applicant", "Unit ID", "Address", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        for (Application app : context.applications.getApplicationsAwaitingReview()) {
            User applicant = context.users.findUserById(app.getApplicantId());
            Property property = context.properties.findPropertyByUnitId(app.getUnitId());
            model.addRow(new Object[]{app.getApplicationID(),
                applicant == null ? app.getApplicantId() : applicant.getName(), app.getUnitId(),
                property == null ? "" : property.getAddress(), app.getStatus()});
        }
        dataTable.setModel(model);
        dataTable.setAutoCreateRowSorter(true);
    }

    private void review(boolean approve) {
        if (!RoleMenuSupport.connected(this, context)) return;
        int selected = dataTable.getSelectedRow();
        if (selected < 0) {
            statusLabel.setText("Select an application first.");
            return;
        }
        int modelRow = dataTable.convertRowIndexToModel(selected);
        String id = dataTable.getModel().getValueAt(modelRow, 0).toString();
        boolean success = approve ? context.approvals.approve(id, admin.getUserId()) != null
                : context.approvals.deny(id, admin.getUserId());
        if (!success) {
            statusLabel.setText(reviewFailureMessage(id, approve));
            refresh();
            return;
        }
        context.markUnsavedChanges();
        if (RoleMenuSupport.save(this, context)) {
            statusLabel.setText(approve ? "Application approved and lease created." : "Application denied.");
        }
        refresh();
    }

    private String reviewFailureMessage(String id, boolean approve) {
        Application application = context.applications.getApplication(id);
        if (!context.applications.isAwaitingReview(application)) {
            return "Application not found or already reviewed.";
        }
        if (approve) {
            User applicant = context.users.findUserById(application.getApplicantId());
            if (applicant == null) return "Cannot approve: applicant account was not found.";
            if (!(applicant instanceof Applicant)) return "Cannot approve: account is no longer an applicant.";
            Unit unit = context.properties.findUnit(application.getUnitId());
            if (unit == null) return "Cannot approve: unit was not found.";
            if (!unit.isVacant()) return "Cannot approve: unit is no longer vacant.";
            return "Cannot approve: applicant could not be converted to a tenant.";
        }
        return "Application could not be denied.";
    }

    private void approveButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_approveButtonActionPerformed
        review(true);
    }//GEN-LAST:event_approveButtonActionPerformed

    private void denyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_denyButtonActionPerformed
        review(false);
    }//GEN-LAST:event_denyButtonActionPerformed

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
    private javax.swing.JButton approveButton;
    private javax.swing.JButton backButton;
    private javax.swing.JScrollPane dataScroll;
    private javax.swing.JTable dataTable;
    private javax.swing.JButton denyButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
