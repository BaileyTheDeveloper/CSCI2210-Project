package realestate;

import java.awt.Component;
import java.awt.Dialog;
import java.awt.Window;
import javax.swing.SwingUtilities;

/** Reusable, editable dialog for application messages. */
public class GUIMessageDialog extends javax.swing.JDialog {
    public GUIMessageDialog() {
        this((Window) null, "", "");
    }

    private GUIMessageDialog(Window owner, String title, String text) {
        super(owner, title, Dialog.ModalityType.APPLICATION_MODAL);
        initComponents();
        setTitle(title);
        messageArea.setText(text);
        messageArea.setCaretPosition(0);
        setLocationRelativeTo(owner);
    }

    static void show(Component parent, String title, String message) {
        Window owner = parent instanceof Window ? (Window) parent
                : parent == null ? null : SwingUtilities.getWindowAncestor(parent);
        new GUIMessageDialog(owner, title, message).setVisible(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        messageScroll = new javax.swing.JScrollPane();
        messageArea = new javax.swing.JTextArea();
        okButton = new javax.swing.JButton();
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Message");
        messageArea.setEditable(false);
        messageArea.setColumns(40);
        messageArea.setRows(5);
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageScroll.setViewportView(messageArea);
        okButton.setText("OK");
        okButton.addActionListener(this::okButtonActionPerformed);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup()
                .addGroup(layout.createSequentialGroup().addGap(20).addGroup(layout.createParallelGroup()
                        .addComponent(messageScroll, 400, 400, Short.MAX_VALUE).addComponent(okButton)).addGap(20)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(20).addComponent(messageScroll)
                .addGap(10).addComponent(okButton).addGap(20));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void okButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_okButtonActionPerformed
        dispose();
    }//GEN-LAST:event_okButtonActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextArea messageArea;
    private javax.swing.JScrollPane messageScroll;
    private javax.swing.JButton okButton;
    // End of variables declaration//GEN-END:variables
}
