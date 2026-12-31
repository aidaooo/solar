import java.util.ArrayList;

public class Seller extends User {
    
    // constructor
    public Seller(SystemData data) {
        super("Seller", data);
    }

    // override
    @Override
    public void performAction() {
        System.out.println("Seller management system opened.");
    }

    // create
    public void addMenuItem(MenuItem item) {
        data.addMenuItem(item);
    }

    // read
    public ArrayList<MenuItem> viewMenu() {
        return data.getMenuItems();
    }

    // update 
    public void updateMenuItem(int index, MenuItem item) {
        data.updateMenuItem(index, item);
    }

    // delete
    public void deleteMenuItem(int index) {
        data.deleteMenuItem(index);
    }

    // view completed customer orders
    public ArrayList<Receipt> viewCustomerOrders() {
        return data.getReceipts();
    }

    // view payment history
    public ArrayList<Payment> viewPaymentRecords() {
        return data.getPaymentRecords();
    }
}
