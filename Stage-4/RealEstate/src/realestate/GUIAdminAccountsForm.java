package realestate;

import java.util.Arrays;

public class GUIAdminAccountsForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private GUIUserService service;

    public GUIAdminAccountsForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIAdminAccountsForm(GuiContext context, javax.swing.JFrame parent, AdminUser admin) {
        this();
        this.context = context;
        this.parent = parent;
        service = new GUIUserService(context.users, context.registration, admin.getUserId());
        refresh();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        dataScroll = new javax.swing.JScrollPane();
        dataArea = new javax.swing.JTextArea();
        idLabel = new javax.swing.JLabel();
        idField = new javax.swing.JTextField();
        nameLabel = new javax.swing.JLabel();
        nameField = new javax.swing.JTextField();
        emailLabel = new javax.swing.JLabel();
        emailField = new javax.swing.JTextField();
        phoneLabel = new javax.swing.JLabel();
        phoneField = new javax.swing.JTextField();
        passwordLabel = new javax.swing.JLabel();
        passwordField = new javax.swing.JPasswordField();
        specialtyLabel = new javax.swing.JLabel();
        specialtyField = new javax.swing.JTextField();
        createOwnerButton = new javax.swing.JButton();
        createStaffButton = new javax.swing.JButton();
        editButton = new javax.swing.JButton();
        deleteButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Manage user accounts");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("User accounts (blank edit fields keep current values)");
        dataArea.setEditable(false);
        dataArea.setColumns(60);
        dataArea.setRows(10);
        dataScroll.setViewportView(dataArea);
        idLabel.setText("User ID");
        nameLabel.setText("Name");
        emailLabel.setText("Email");
        phoneLabel.setText("Phone");
        passwordLabel.setText("Password");
        specialtyLabel.setText("Specialty");
        createOwnerButton.setText("Create owner");
        createOwnerButton.addActionListener(this::createOwnerButtonActionPerformed);
        createStaffButton.setText("Create maintenance staff");
        createStaffButton.addActionListener(this::createStaffButtonActionPerformed);
        editButton.setText("Edit user");
        editButton.addActionListener(this::editButtonActionPerformed);
        deleteButton.setText("Delete user");
        deleteButton.addActionListener(this::deleteButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        statusLabel.setText(" ");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(dataScroll, 500, 500, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup().addComponent(idLabel).addGap(8).addComponent(idField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(nameLabel).addGap(8).addComponent(nameField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(emailLabel).addGap(8).addComponent(emailField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(phoneLabel).addGap(8).addComponent(phoneField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(passwordLabel).addGap(8).addComponent(passwordField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(specialtyLabel).addGap(8).addComponent(specialtyField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(createOwnerButton).addGap(8).addComponent(createStaffButton))
                        .addGroup(layout.createSequentialGroup().addComponent(editButton).addGap(8).addComponent(deleteButton).addGap(8).addComponent(backButton))
                        .addComponent(statusLabel)
                ).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20)
                .addComponent(titleLabel).addGap(8)
                .addComponent(dataScroll, 140, 180, Short.MAX_VALUE).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(idLabel).addComponent(idField).addComponent(nameLabel).addComponent(nameField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(emailLabel).addComponent(emailField).addComponent(phoneLabel).addComponent(phoneField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(passwordLabel).addComponent(passwordField).addComponent(specialtyLabel).addComponent(specialtyField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(createOwnerButton).addComponent(createStaffButton)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(editButton).addComponent(deleteButton).addComponent(backButton)).addGap(8)
                .addComponent(statusLabel).addGap(8)
                .addGap(12));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refresh() {
        StringBuilder text = new StringBuilder("ID | Role | Name | Email | Phone | Active\n");
        for (String[] row : service.rows()) {
            text.append(String.join(" | ", row)).append('\n');
        }
        dataArea.setText(text.toString());
        dataArea.setCaretPosition(0);
    }

    private void change(String action) {
        if (!RoleMenuSupport.connected(this, context)) return;
        char[] chars = passwordField.getPassword();
        try {
            String result;
            if ("createOwner".equals(action) || "createStaff".equals(action)) {
                result = service.create(nameField.getText(), emailField.getText(), phoneField.getText(),
                        new String(chars), specialtyField.getText(), "createStaff".equals(action));
            } else if ("edit".equals(action)) {
                result = service.edit(idField.getText(), nameField.getText(), emailField.getText(),
                        phoneField.getText(), new String(chars));
            } else {
                result = service.delete(idField.getText());
            }
            passwordField.setText("");
            context.markUnsavedChanges();
            if (RoleMenuSupport.save(this, context)) statusLabel.setText(result);
            else statusLabel.setText("Changed in memory; save failed.");
            refresh();
        } catch (IllegalArgumentException ex) {
            statusLabel.setText(ex.getMessage());
        } finally {
            Arrays.fill(chars, '\0');
        }
    }

    private void createOwnerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createOwnerButtonActionPerformed
 change("createOwner"); }//GEN-LAST:event_createOwnerButtonActionPerformed
    private void createStaffButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createStaffButtonActionPerformed
 change("createStaff"); }//GEN-LAST:event_createStaffButtonActionPerformed
    private void editButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_editButtonActionPerformed
 change("edit"); }//GEN-LAST:event_editButtonActionPerformed
    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteButtonActionPerformed
 change("delete"); }//GEN-LAST:event_deleteButtonActionPerformed
    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
 closeForm(); }//GEN-LAST:event_backButtonActionPerformed
    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
 closeForm(); }//GEN-LAST:event_formWindowClosing
    private void closeForm() {
        if (parent != null) parent.setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton backButton;
    private javax.swing.JButton createOwnerButton;
    private javax.swing.JButton createStaffButton;
    private javax.swing.JScrollPane dataScroll;
    private javax.swing.JTextArea dataArea;
    private javax.swing.JButton deleteButton;
    private javax.swing.JButton editButton;
    private javax.swing.JTextField emailField;
    private javax.swing.JLabel emailLabel;
    private javax.swing.JTextField idField;
    private javax.swing.JLabel idLabel;
    private javax.swing.JTextField nameField;
    private javax.swing.JLabel nameLabel;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel passwordLabel;
    private javax.swing.JTextField phoneField;
    private javax.swing.JLabel phoneLabel;
    private javax.swing.JTextField specialtyField;
    private javax.swing.JLabel specialtyLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
