package realestate;

import java.util.function.Supplier;

public class GUIPropertyManagementForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private GUIPropertyService properties;

    public GUIPropertyManagementForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIPropertyManagementForm(GuiContext context, javax.swing.JFrame parent) {
        this();
        this.context = context;
        this.parent = parent;
        this.properties = new PropertyAdminMenu(null, context.properties, context.users);
        refresh();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        titleLabel = new javax.swing.JLabel();
        dataScroll = new javax.swing.JScrollPane();
        dataArea = new javax.swing.JTextArea();
        propertyLabel = new javax.swing.JLabel();
        propertyField = new javax.swing.JTextField();
        ownerLabel = new javax.swing.JLabel();
        ownerField = new javax.swing.JTextField();
        addressLabel = new javax.swing.JLabel();
        addressField = new javax.swing.JTextField();
        typeLabel = new javax.swing.JLabel();
        typeField = new javax.swing.JTextField();
        addPropertyButton = new javax.swing.JButton();
        updatePropertyButton = new javax.swing.JButton();
        deletePropertyButton = new javax.swing.JButton();
        assignOwnerButton = new javax.swing.JButton();
        unitLabel = new javax.swing.JLabel();
        unitField = new javax.swing.JTextField();
        numberLabel = new javax.swing.JLabel();
        numberField = new javax.swing.JTextField();
        rentLabel = new javax.swing.JLabel();
        rentField = new javax.swing.JTextField();
        bedsLabel = new javax.swing.JLabel();
        bedsField = new javax.swing.JTextField();
        bathsLabel = new javax.swing.JLabel();
        bathsField = new javax.swing.JTextField();
        addUnitButton = new javax.swing.JButton();
        updateRentButton = new javax.swing.JButton();
        deleteUnitButton = new javax.swing.JButton();
        backButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Manage properties and units");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Properties and units (blank update fields keep current values)");
        dataArea.setEditable(false);
        dataArea.setColumns(60);
        dataArea.setRows(10);
        dataScroll.setViewportView(dataArea);
        propertyLabel.setText("Property ID");
        ownerLabel.setText("Owner ID");
        addressLabel.setText("Address");
        typeLabel.setText("Type");
        addPropertyButton.setText("Add property");
        addPropertyButton.addActionListener(this::addPropertyButtonActionPerformed);
        updatePropertyButton.setText("Update property");
        updatePropertyButton.addActionListener(this::updatePropertyButtonActionPerformed);
        deletePropertyButton.setText("Delete property");
        deletePropertyButton.addActionListener(this::deletePropertyButtonActionPerformed);
        assignOwnerButton.setText("Assign owner");
        assignOwnerButton.addActionListener(this::assignOwnerButtonActionPerformed);
        unitLabel.setText("Unit ID");
        numberLabel.setText("Unit number");
        rentLabel.setText("Rent");
        bedsLabel.setText("Bedrooms");
        bathsLabel.setText("Bathrooms");
        addUnitButton.setText("Add unit");
        addUnitButton.addActionListener(this::addUnitButtonActionPerformed);
        updateRentButton.setText("Update rent");
        updateRentButton.addActionListener(this::updateRentButtonActionPerformed);
        deleteUnitButton.setText("Delete unit");
        deleteUnitButton.addActionListener(this::deleteUnitButtonActionPerformed);
        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);
        statusLabel.setText(" ");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(titleLabel)
                        .addComponent(dataScroll, 500, 500, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup().addComponent(propertyLabel).addGap(8).addComponent(propertyField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(ownerLabel).addGap(8).addComponent(ownerField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(addressLabel).addGap(8).addComponent(addressField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(typeLabel).addGap(8).addComponent(typeField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(addPropertyButton).addGap(8).addComponent(updatePropertyButton).addGap(8).addComponent(deletePropertyButton).addGap(8).addComponent(assignOwnerButton))
                        .addGroup(layout.createSequentialGroup().addComponent(unitLabel).addGap(8).addComponent(unitField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(numberLabel).addGap(8).addComponent(numberField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(rentLabel).addGap(8).addComponent(rentField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(bedsLabel).addGap(8).addComponent(bedsField, 70, 120, Short.MAX_VALUE).addGap(8).addComponent(bathsLabel).addGap(8).addComponent(bathsField, 70, 120, Short.MAX_VALUE))
                        .addGroup(layout.createSequentialGroup().addComponent(addUnitButton).addGap(8).addComponent(updateRentButton).addGap(8).addComponent(deleteUnitButton).addGap(8).addComponent(backButton))
                        .addComponent(statusLabel)
                ).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20)
                .addComponent(titleLabel).addGap(8)
                .addComponent(dataScroll, 140, 180, Short.MAX_VALUE).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(propertyLabel).addComponent(propertyField).addComponent(ownerLabel).addComponent(ownerField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(addressLabel).addComponent(addressField).addComponent(typeLabel).addComponent(typeField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(addPropertyButton).addComponent(updatePropertyButton).addComponent(deletePropertyButton).addComponent(assignOwnerButton)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(unitLabel).addComponent(unitField).addComponent(numberLabel).addComponent(numberField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rentLabel).addComponent(rentField).addComponent(bedsLabel).addComponent(bedsField).addComponent(bathsLabel).addComponent(bathsField)).addGap(8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(addUnitButton).addComponent(updateRentButton).addComponent(deleteUnitButton).addComponent(backButton)).addGap(8)
                .addComponent(statusLabel).addGap(8)
                .addGap(12));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void refresh() {
        dataArea.setText("Properties and units:\n" + properties.listProperties()
                + "\nOwners:\n" + properties.listOwners());
        dataArea.setCaretPosition(0);
    }

    private void perform(Supplier<String> action) {
        if (!RoleMenuSupport.connected(this, context)) return;
        try {
            String message = action.get();
            context.markUnsavedChanges();
            if (RoleMenuSupport.save(this, context)) statusLabel.setText(message);
            else statusLabel.setText("Changed in memory; save failed.");
            refresh();
        } catch (NumberFormatException ex) {
            statusLabel.setText("Enter valid numeric values for rent, bedrooms and bathrooms.");
        } catch (IllegalArgumentException ex) {
            statusLabel.setText(ex.getMessage());
        }
    }

    private void addPropertyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addPropertyButtonActionPerformed

        perform(() -> properties.addProperty(addressField.getText(), typeField.getText()));
    }//GEN-LAST:event_addPropertyButtonActionPerformed

    private void updatePropertyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updatePropertyButtonActionPerformed

        perform(() -> properties.updateProperty(propertyField.getText(), addressField.getText(), typeField.getText()));
    }//GEN-LAST:event_updatePropertyButtonActionPerformed

    private void deletePropertyButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deletePropertyButtonActionPerformed

        perform(() -> properties.deleteProperty(propertyField.getText()));
    }//GEN-LAST:event_deletePropertyButtonActionPerformed

    private void addUnitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addUnitButtonActionPerformed

        perform(() -> properties.addUnit(propertyField.getText(), numberField.getText(),
                Double.parseDouble(rentField.getText().trim()), Integer.parseInt(bedsField.getText().trim()),
                Integer.parseInt(bathsField.getText().trim())));
    }//GEN-LAST:event_addUnitButtonActionPerformed

    private void updateRentButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateRentButtonActionPerformed

        perform(() -> properties.updateUnitRent(unitField.getText(), Double.parseDouble(rentField.getText().trim())));
    }//GEN-LAST:event_updateRentButtonActionPerformed

    private void deleteUnitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteUnitButtonActionPerformed

        perform(() -> properties.deleteUnit(unitField.getText()));
    }//GEN-LAST:event_deleteUnitButtonActionPerformed

    private void assignOwnerButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignOwnerButtonActionPerformed

        perform(() -> properties.assignOwner(propertyField.getText(), ownerField.getText()));
    }//GEN-LAST:event_assignOwnerButtonActionPerformed

    private void backButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backButtonActionPerformed
 closeForm(); }//GEN-LAST:event_backButtonActionPerformed
    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
 closeForm(); }//GEN-LAST:event_formWindowClosing
    private void closeForm() {
        if (parent != null) parent.setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addPropertyButton;
    private javax.swing.JButton addUnitButton;
    private javax.swing.JTextField addressField;
    private javax.swing.JLabel addressLabel;
    private javax.swing.JButton assignOwnerButton;
    private javax.swing.JButton backButton;
    private javax.swing.JTextField bathsField;
    private javax.swing.JLabel bathsLabel;
    private javax.swing.JTextField bedsField;
    private javax.swing.JLabel bedsLabel;
    private javax.swing.JScrollPane dataScroll;
    private javax.swing.JTextArea dataArea;
    private javax.swing.JButton deletePropertyButton;
    private javax.swing.JButton deleteUnitButton;
    private javax.swing.JTextField numberField;
    private javax.swing.JLabel numberLabel;
    private javax.swing.JTextField ownerField;
    private javax.swing.JLabel ownerLabel;
    private javax.swing.JTextField propertyField;
    private javax.swing.JLabel propertyLabel;
    private javax.swing.JTextField rentField;
    private javax.swing.JLabel rentLabel;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextField typeField;
    private javax.swing.JLabel typeLabel;
    private javax.swing.JTextField unitField;
    private javax.swing.JLabel unitLabel;
    private javax.swing.JButton updatePropertyButton;
    private javax.swing.JButton updateRentButton;
    // End of variables declaration//GEN-END:variables
}
