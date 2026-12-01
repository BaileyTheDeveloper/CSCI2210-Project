package realestate;

public class GUIPropertyMenu extends javax.swing.JFrame {

    private GuiPropertyService properties;
    private GUIAdminMenu adminMenu;

    public GUIPropertyMenu() {
        initComponents();
    }

    public GUIPropertyMenu(GuiPropertyService properties, GUIAdminMenu adminMenu) {
        this();
        this.properties = java.util.Objects.requireNonNull(properties);
        this.adminMenu = java.util.Objects.requireNonNull(adminMenu);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        TitleLabel = new javax.swing.JLabel();
        AddPropertyBtn = new javax.swing.JButton();
        UpdatePropertyBtn = new javax.swing.JButton();
        DeletePropertyBtn = new javax.swing.JButton();
        AddUnitBtn = new javax.swing.JButton();
        UpdateRentBtn = new javax.swing.JButton();
        DeleteUnitBtn = new javax.swing.JButton();
        ListBtn = new javax.swing.JButton();
        AssignOwnerBtn = new javax.swing.JButton();
        BackBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Property Management");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        TitleLabel.setFont(new java.awt.Font("Arial", 0, 30)); // NOI18N
        TitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        TitleLabel.setText("Property Management");
        AddPropertyBtn.setText("Add property");
        AddPropertyBtn.addActionListener(this::PropertyOptionActionPerformed);
        UpdatePropertyBtn.setText("Update property address / type");
        UpdatePropertyBtn.addActionListener(this::PropertyOptionActionPerformed);
        DeletePropertyBtn.setText("Delete property");
        DeletePropertyBtn.addActionListener(this::PropertyOptionActionPerformed);
        AddUnitBtn.setText("Add unit");
        AddUnitBtn.addActionListener(this::PropertyOptionActionPerformed);
        UpdateRentBtn.setText("Update unit rent");
        UpdateRentBtn.addActionListener(this::PropertyOptionActionPerformed);
        DeleteUnitBtn.setText("Delete unit");
        DeleteUnitBtn.addActionListener(this::PropertyOptionActionPerformed);
        ListBtn.setText("List properties and units");
        ListBtn.addActionListener(this::PropertyOptionActionPerformed);
        AssignOwnerBtn.setText("Assign property to an owner");
        AssignOwnerBtn.addActionListener(this::PropertyOptionActionPerformed);
        BackBtn.setText("Back");
        BackBtn.addActionListener(this::BackBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TitleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 340, Short.MAX_VALUE)
                    .addComponent(AddPropertyBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(UpdatePropertyBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DeletePropertyBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(AddUnitBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(UpdateRentBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DeleteUnitBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ListBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(AssignOwnerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BackBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(50, 50, 50))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(TitleLabel)
                .addGap(20, 20, 20)
                .addComponent(AddPropertyBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UpdatePropertyBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DeletePropertyBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AddUnitBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UpdateRentBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DeleteUnitBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ListBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(AssignOwnerBtn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BackBtn)
                .addGap(25, 25, 25))
        );
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void PropertyOptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PropertyOptionActionPerformed
        if (properties == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Run the project and log in to manage properties.");
            return;
        }

        Object source = evt.getSource();
        if (source == ListBtn) {
            javax.swing.JTextArea text = new javax.swing.JTextArea(
                    properties.listProperties() + "\nOwners:\n" + properties.listOwners(), 20, 60);
            text.setEditable(false);
            text.setCaretPosition(0);
            javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(text),
                    "Properties and units", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        } else if (source == AddPropertyBtn) {
            String[] values = prompt("Add property", "Address", "Dwelling type");
            if (values != null) perform(() -> properties.addProperty(values[0], values[1]));
        } else if (source == UpdatePropertyBtn) {
            String[] values = prompt("Update property", "Property ID", "New address (blank to keep)",
                    "New dwelling type (blank to keep)");
            if (values != null) perform(() -> properties.updateProperty(values[0], values[1], values[2]));
        } else if (source == DeletePropertyBtn) {
            String[] values = prompt("Delete property", "Property ID");
            if (values != null && confirmDelete("property and its units")) {
                perform(() -> properties.deleteProperty(values[0]));
            }
        } else if (source == AddUnitBtn) {
            String[] values = prompt("Add unit", "Property ID", "Unit number", "Monthly rent", "Bedrooms", "Bathrooms");
            if (values != null) perform(() -> properties.addUnit(values[0], values[1],
                    decimal(values[2]), integer(values[3]), integer(values[4])));
        } else if (source == UpdateRentBtn) {
            String[] values = prompt("Update unit rent", "Unit ID", "New monthly rent");
            if (values != null) perform(() -> properties.updateUnitRent(values[0], decimal(values[1])));
        } else if (source == DeleteUnitBtn) {
            String[] values = prompt("Delete unit", "Unit ID");
            if (values != null && confirmDelete("unit")) {
                perform(() -> properties.deleteUnit(values[0]));
            }
        } else if (source == AssignOwnerBtn) {
            String[] values = prompt("Assign owner", "Property ID", "Owner user ID (see List properties and units)");
            if (values != null) perform(() -> properties.assignOwner(values[0], values[1]));
        }
    }//GEN-LAST:event_PropertyOptionActionPerformed

    private void BackBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackBtnActionPerformed
        dispose();
    }//GEN-LAST:event_BackBtnActionPerformed

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        if (adminMenu != null) {
            adminMenu.setVisible(true);
        }
    }//GEN-LAST:event_formWindowClosed

    private String[] prompt(String title, String... labels) {
        javax.swing.JPanel panel = new javax.swing.JPanel(new java.awt.GridLayout(0, 1, 0, 4));
        javax.swing.JTextField[] fields = new javax.swing.JTextField[labels.length];
        for (int i = 0; i < labels.length; i++) {
            panel.add(new javax.swing.JLabel(labels[i]));
            fields[i] = new javax.swing.JTextField(24);
            panel.add(fields[i]);
        }
        int result = javax.swing.JOptionPane.showConfirmDialog(this, panel, title,
                javax.swing.JOptionPane.OK_CANCEL_OPTION, javax.swing.JOptionPane.PLAIN_MESSAGE);
        if (result != javax.swing.JOptionPane.OK_OPTION) {
            return null;
        }
        String[] values = new String[fields.length];
        for (int i = 0; i < fields.length; i++) {
            values[i] = fields[i].getText().trim();
        }
        return values;
    }

    private boolean confirmDelete(String item) {
        return javax.swing.JOptionPane.showConfirmDialog(this,
                "Delete this " + item + "?\nRelated leases, applications and work orders are not removed.",
                "Confirm deletion", javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.WARNING_MESSAGE) == javax.swing.JOptionPane.YES_OPTION;
    }

    private double decimal(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Enter a valid monthly rent.");
        }
    }

    private int integer(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Bedrooms and bathrooms must be whole numbers.");
        }
    }

    private void perform(java.util.function.Supplier<String> operation) {
        try {
            javax.swing.JOptionPane.showMessageDialog(this, operation.get());
        } catch (IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, ex.getMessage(), "Property management",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new GUIPropertyMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddPropertyBtn;
    private javax.swing.JButton AddUnitBtn;
    private javax.swing.JButton AssignOwnerBtn;
    private javax.swing.JButton BackBtn;
    private javax.swing.JButton DeletePropertyBtn;
    private javax.swing.JButton DeleteUnitBtn;
    private javax.swing.JButton ListBtn;
    private javax.swing.JLabel TitleLabel;
    private javax.swing.JButton UpdatePropertyBtn;
    private javax.swing.JButton UpdateRentBtn;
    // End of variables declaration//GEN-END:variables
}
