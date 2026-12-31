public class Payment {
    
    //Atributes
    private double totalAmount;
    private double amountPaid;
    private double balance;

    //Constructor
    public Payment(double totalAmount, double amountPaid) {

        if (totalAmount <= 0 || Double.isNaN(totalAmount) || Double.isInfinite(totalAmount)) {

            throw new IllegalArgumentException("Total amount must be a valid positive number.");
        }

        if (amountPaid < 0 || Double.isNaN(amountPaid) || Double.isInfinite(amountPaid)) {
            throw new IllegalArgumentException("Payment amount must be a valid non-negative number.");
        }

        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.balance = calculateBalance();
    }

    //Calculate  balance
    public double calculateBalance() {
        double balance = amountPaid - totalAmount;

        return Math.round(balance * 100.0)/100.0;
    }

    //Check payment sufficiency
    public boolean isPaymentSufficient() {
        return amountPaid >= totalAmount;
    }

    //Accessors
    public double getTotalAmount(){
        return totalAmount;
    }

    public double getAmountPaid(){
        return amountPaid;
    }

    public double getBalance() {
        return balance;
    }
}
