import java.util.ArrayList;

public class Cart {
    // Attribute
    private ArrayList<Order> orders;
    private static final double TAX_RATE = 0.06;

    // constructor
    public Cart() {
        orders = new ArrayList<Order>();
    }

    // Create
    public void addOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException(
                "Order cannot be null." // error message
            );
        }
        orders.add(order);
    }
    // Delete 
    public void removeOrder(int index) {
        orders.remove(index);
    }

    // update
    public void updateQuantity(int index, int quantity) {
        orders.get(index).setQuantity(quantity);
    }

    // read
    public ArrayList<Order> getOrders() {
        return new ArrayList<Order>(orders);
    }

    // get number of order entries
    public int getItemCount() {
        return orders.size();
    }

    // calculate subtotal 
    public double calculateSubtotal() {
        double subtotal = 0;

        for (int i = 0; i < orders.size(); i++) {
            subtotal += orders.get(i).calculateSubtotal();
        }

        return Math.round(subtotal * 100.00) / 100.0;
    }

    // calculate tax
    public double calculateTax() {
        double tax = calculateSubtotal() * TAX_RATE;
        return Math.round(tax * 100.00) / 100.0;
    }

        // calculate final total
    public double calculateTotal() {
            double total = calculateSubtotal() + calculateTax();
        return Math.round(total * 100.0) / 100.0;
    }
        
    // remove all orders
        public void clearCart() {
       orders.clear();
    }
}

