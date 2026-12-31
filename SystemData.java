import java.util.ArrayList;

public class SystemData {
    
    //Atributes
    private ArrayList<MenuItem> burgerMenu;
    private ArrayList<Receipt> receipts;

    //Constructor
    public SystemData(){

        burgerMenu = new ArrayList<MenuItem>();
        receipts = new ArrayList<Receipt>();

        //Default burger menu
        burgerMenu.add(new MenuItem ("Beef Burger", 7.00));
        burgerMenu.add(new MenuItem ("Chicken Burger", 6.00));
        burgerMenu.add(new MenuItem ("Lamb Burger", 9.00));
        burgerMenu.add(new MenuItem ("Fish Burger", 6.50));

    }

    //Create
    public void addMenuItem(MenuItem item) {

        if (item == null) {
        throw new IllegalArgumentException("Menu item cannot be null.");
        }

        burgerMenu.add(item);
    }

    //Read
    public ArrayList<MenuItem> getMenuItems() {
        return new ArrayList<MenuItem>(burgerMenu);
    }

    //Update
    public void updateMenuItem(int index, MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Menu item cannot be null.");
        }

        burgerMenu.set(index, item);
    }

    //Delete
    public void deleteMenuItem(int index) {
        burgerMenu.remove(index);
    }

    //Save successful purchase
    public void saveReceipt(Receipt receipt) {

        if(receipt == null) {
            throw new IllegalArgumentException("Receipt cannot be null.");
        }

        receipts.add(receipt);
    }

    //Get purchase history
    public ArrayList<Receipt> getReceipts() {
        return new ArrayList<Receipt>(receipts);
    }

    //Get payment history
    public ArrayList<Payment> getPaymentRecords() {

        ArrayList<Payment> payment = new ArrayList<Payment>();

        for (int i = 0; i < receipts.size(); i++) {
            payment.add(receipts.get(i).getPayment());
        }
        return payment;
    }
}
