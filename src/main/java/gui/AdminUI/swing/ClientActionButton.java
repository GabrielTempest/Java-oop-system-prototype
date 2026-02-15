
package gui.AdminUI.swing;

import java.awt.FlowLayout;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import controller.objects.Customers;
import controller.CustomerController;


public class ClientActionButton extends actionButton{
    public ClientActionButton(JTable table, int modelRow) {
        super(table, modelRow);
        setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
    }
    
    @Override
    protected void onEdit() {
        Object[] rowData = getRowData();
        Customers customer = extractPropertyFromRow(rowData);
        CustomerController controller = new CustomerController();
        controller.updateUser(customer);
    }
    
    @Override
    protected void onDelete() {
        Object[] rowData = getRowData();
        Customers customer1 = extractPropertyFromRow(rowData);
        CustomerController controller = new CustomerController();
        controller.deleteUserById(customer1.getUserID());
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.removeRow(modelRow);
    }
    
    private Customers extractPropertyFromRow(Object[] rowData) {
        // Much cleaner - we have all the data at once
        int id = (int) rowData[0];        // ID column
        System.out.println(id);
        String fullName  = (String) rowData[1];      // Name column  
        String userName = (String) rowData[2];      // Type column
        String email = (String) rowData[3];   // Address column
        
        String date = (String) rowData[4];
        
        Customers customer = new Customers();
        customer.setUserID(id);
        customer.setCreatedAt(date);
        customer.setFullName(fullName);
        customer.setEmail(email);
        customer.setUsername(userName);
        customer.setPassword("123");
        customer.setStatus("Verified");
        return customer;
    }
}
