package realestate;

public class GUIAssignedWorkOrdersForm extends javax.swing.JFrame {
    private GuiContext context;
    private javax.swing.JFrame parent;
    private MaintenanceStaff user;

    public GUIAssignedWorkOrdersForm() {
        initComponents();
        setLocationRelativeTo(null);
    }

    GUIAssignedWorkOrdersForm(GuiContext context, javax.swing.JFrame parent, MaintenanceStaff user) {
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
        setTitle("My assigned work orders");
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent evt) {
                formWindowClosing(evt);
            }
        });

        titleLabel.setText("My assigned work orders");

        dataArea.setEditable(false);
        dataArea.setColumns(60);
        dataArea.setRows(16);
        dataScroll.setViewportView(dataArea);

        backButton.setText("Back");
        backButton.addActionListener(this::backButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titleLabel)
                    .addComponent(dataScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                    .addComponent(backButton))
                .addGap(20, 20, 20))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(titleLabel)
                .addGap(8, 8, 8)
                .addComponent(dataScroll, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                .addGap(8, 8, 8)
                .addComponent(backButton)
                .addGap(20, 20, 20))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loadData() {
        StringBuilder text = new StringBuilder();
        for (WorkOrder order : context.workOrders.getWorkOrdersAssignedTo(user.getUserId())) {
            text.append(context.workOrders.describe(order)).append('\n');
            if (order instanceof Inspection) {
                Inspection inspection = (Inspection) order;
                text.append("  Notes: ").append(inspection.getInspectorNotes()).append("\n  Checklist: ")
                    .append(inspection.getChecklist()).append('\n');
            }
        }
        dataArea.setText(text.length() == 0 ? "No assigned work orders." : text.toString());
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
