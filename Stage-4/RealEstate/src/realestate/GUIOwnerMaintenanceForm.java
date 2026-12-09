package realestate;

public class GUIOwnerMaintenanceForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private Owner user;

    public GUIOwnerMaintenanceForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIOwnerMaintenanceForm(GuiContext context, javax.swing.JFrame parent, Owner user) {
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
        setTitle("Maintenance on my properties");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) { formWindowClosing(evt); }
        });
        titleLabel.setText("Maintenance on my properties");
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
        StringBuilder text = new StringBuilder();
        for (WorkOrder order : context.workOrders.getWorkOrders()) {
            Property property = context.properties.findPropertyByUnitId(order.getUnitId());
            if (property != null && user.getUserId().equalsIgnoreCase(property.getOwnerId()))
                text.append(context.workOrders.describe(order)).append('\n');
        }
        dataArea.setText(text.length() == 0 ? "No work orders for your properties." : text.toString());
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
