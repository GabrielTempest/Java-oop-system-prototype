package gui.AdminUI.swing;

import java.awt.FlowLayout;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import gui.testObject.Property;
import gui.testObject.PropertyControl;


public class PropertyActionButton extends actionButton{
    public PropertyActionButton(JTable table, int modelRow) {
        super(table, modelRow);
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
    }
    
    @Override
    protected void onEdit() {
//        Object[] rowData = getRowData();
//        Property property = extractPropertyFromRow(rowData);
//        PropertyControl controller = new PropertyControl(property);
//        controller.updateProperty();
        System.out.println("Completed");
    }
    
    @Override
    protected void onDelete() {
//        Object[] rowData = getRowData();
//        Property property = extractPropertyFromRow(rowData);
//        PropertyControl controller = new PropertyControl(property);
//        controller.deleteProperty();
//        DefaultTableModel model = (DefaultTableModel) table.getModel();
//        model.removeRow(modelRow);
    	System.out.println("Completed");
    }
    
    private Property extractPropertyFromRow(Object[] rowData) {
        // Much cleaner - we have all the data at once
        String id = (String) rowData[0];        // ID column
        String name = (String) rowData[1];      // Name column  
        String type = (String) rowData[2];      // Type column
        String address = (String) rowData[3];   // Address column
        
        // Parse price (remove $ and commas)
        String priceStr = (String) rowData[4];
        double price = Double.parseDouble(priceStr.replace("$", "").replace(",", ""));
        
        String status = (String) rowData[5];    // Status column
        
        return new Property(id, name, type, address, price, status);
    }
}
