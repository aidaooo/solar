public class Order {
    
    //Attributes
    private String burgerName;
    private double burgerPrice;
    private String[] toppings; // array for multiple add-ons
    private double toppingsCost;
    private String addOnName;
    private double addOnCost;
    private int quantity;

    //Constructor
    public Order(String burgerName, double burgerPrice, String[] toppings, double toppingsCost, String addOnName, double addOnCost, int quantity) {

        this.burgerName = burgerName;
        this.burgerPrice = burgerPrice;
        this.toppingsCost = toppingsCost;
        this.addOnName = addOnName;
        this.addOnCost = addOnCost;

        //Copy selected toppings
        this.toppings = new String[toppings.length];

        for (int i = 0; i < toppings.length; i++) {
            this.toppings[i] = toppings[i];
        }

        setQuantity(quantity);
    }

    //Accessor
    public int getQuantity() {
        return quantity;
    }

    //Mutator
    public void setQuantity(int quantity) {

        if(quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be at least 1.");
        }
        this.quantity = quantity;
    }

    //Calculate subtotal
    public double calculateSubtotal() {
        return (burgerPrice + toppingsCost + addOnCost) * quantity;
    }

    //Generate order summary
    public String generateOrderSummary() {
        String summary = "Burger: " + burgerName;

        summary = summary + String.format("\nBurger Price: RM%.2f", burgerPrice);

        summary = summary + "\nToppings: ";

        if(toppings.length == 0) {
            summary = summary + "None";
        } else {
            for (int i = 0; i < toppings.length; i++) {
                summary = summary + toppings[i];

                if (i < toppings.length - 1) {
                    summary = summary + ", ";
                }
            }
        }

        summary = summary + String.format("\nToppings Cost: RM%.2f", toppingsCost);
        summary = summary + "\nAdd-on: " +  addOnName;
        summary = summary + String.format("\nAdd-on Cost: RM%.2f", addOnCost);
        summary = summary + "\nQuantity: " +  quantity;
        summary = summary + String.format("\nSubtotal: RM%.2f", calculateSubtotal());
        
        return summary;
    }
}
