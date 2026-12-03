package realestate;

import java.util.List;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Builds the read-only tables the GUIs use to show lists of data.
 */
final class GUITables {
    private GUITables() {
    }

    static JTable createTable(String[] columns, List<String[]> rows) {
        JTable table = new JTable();
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setFillsViewportHeight(true);
        table.setRowHeight(22);
        table.getTableHeader().setReorderingAllowed(false);
        setRows(table, columns, rows);
        return table;
    }

    /**
     * Replaces the contents of a table made by createTable. Cells cannot be edited.
     */
    static void setRows(JTable table, String[] columns, List<String[]> rows) {
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (String[] row : rows) {
            model.addRow(row);
        }
        table.setModel(model);
    }

    static JScrollPane scroll(JTable table) {
        return new JScrollPane(table);
    }
}
