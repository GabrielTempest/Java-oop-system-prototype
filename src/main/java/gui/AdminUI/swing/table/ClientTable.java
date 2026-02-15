package gui.AdminUI.swing.table;

import gui.AdminUI.swing.ClientActionButton;
import java.awt.Color;
import java.awt.Component;
import javax.swing.DefaultCellEditor;
import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableModel;


public class ClientTable extends Table{
    public ClientTable() {
        super();
        setupActionColumn();
//        customizeClientTable();
    }
    
    @Override
    public void setModel(TableModel model) {
        super.setModel(model);
        // Setup after model is set (columns now exist)
        setupActionColumn();
    }
    
    protected void setupActionColumn(){
        if (getColumnModel() != null && getColumnCount() > 0) {
            int actionColumn = getActionColumnIndex();
            

            if (actionColumn >= 0 && actionColumn < getColumnCount()) {
                System.out.println("Setting renderer for column " + actionColumn);
                getColumnModel().getColumn(actionColumn).setCellRenderer(createActionRenderer());
                getColumnModel().getColumn(actionColumn).setCellEditor(createActionEditor());
            } else {
                System.out.println("Invalid action column index!");
            }
        
        }
    }    
    private TableCellRenderer createActionRenderer() {
    return new TableCellRenderer() {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                     boolean isSelected, boolean hasFocus,
                                                     int row, int column) {
            // Always return button for the action column
            int modelRow = table.convertRowIndexToModel(row);
            ClientActionButton button = new ClientActionButton(table, modelRow);
            button.setBackground(Color.WHITE);
            button.setFocusable(false);
//            if (isSelected) {
//                button.setBackground(new Color(239, 244, 255));
//            } else {
//                button.setBackground(Color.WHITE);
//            }
            
            return button;
                }
            };
        }
    
    private TableCellEditor createActionEditor() {
    return new DefaultCellEditor(new JCheckBox()) {
        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                                                    boolean isSelected, int row, int column) {
            int modelRow = table.convertRowIndexToModel(row);
            ClientActionButton button = new ClientActionButton(table, modelRow);
            button.setBackground(Color.WHITE);
            button.setFocusable(false);
            return button;
        }
    };
}
}
