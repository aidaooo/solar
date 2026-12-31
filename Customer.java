import java.util.ArrayList;

public class Customer extends User {
    // Attribute 
    private Cart cart;

    // constructor
    public Customer(SystemData data) {
        super("Customer", data);
        cart = new Cart();
    }

    // override 
    @Override 
    public void performAction() {
        System.out.println("Customer ordering system opened.");
    }

    // Accessor
    public Cart getCart(){
        return cart;
    }

    // Create cart item
    public void addToCart(Order order) {
        cart.addOrder(order);
    }

    // Delete cart item
    public void removeFromCart(int index) {
        cart.removeOrder(index);
    }

    // update cart item
    public void updateQuantity(int index, int quantity) {
        cart.updateQuantity(index, quantity);
    }

    // checkout
    public Receipt checkout(double amountPaid) {
        // check if cart is empty
        if (cart.getItemCount() == 0) {
            throw new IllegalArgumentException(
                "Cart is empty."
            );
        }

        // create payment
        Payment payment = new Payment(
            cart.calculateTotal(), amountPaid
        );

        // validate payment
        if (!payment.isPaymentSufficient()) {
            throw new IllegalArgumentException(
                "Insufficient payment."
            );
        }

        // generate order summary
        String orderSummary = "";
        ArrayList<Order> orders = cart.getOrders();

        for (int i = 0; i < orders.size(); i++) {
            orderSummary += "\nORDER " + (i + 1) + "\n";
            orderSummary += orders.get(i).generateOrderSummary();
            orderSummary += "\n";
        }

        // create receipt
        Receipt receipt = new Receipt(
            payment, orderSummary, cart.calculateSubtotal(), cart.calculateTax()
        );

        // save completed purchase
        data.saveReceipt(receipt);

        // clear cart
        cart.clearCart();

        return receipt;
    }

    // view order history
    public ArrayList<Receipt> viewOrderHistory() {
        return data.getReceipts();
    }

    // view payment history
    public ArrayList<Payment> viewPaymentHistory() {
        return data.getPaymentRecords();
    }
}
