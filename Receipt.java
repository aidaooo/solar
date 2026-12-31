public class Receipt {
    // Attributes
    private Payment payment;
    private String orderSummary;
    private double subtotal;
    private double tax;

    // constructor
    public Receipt(Payment payment, String orderSummary, double subtotal, double tax) {
        if (payment == null) {
            throw new IllegalArgumentException(
                "Payment cannot he null."
            );
        }

        if (!payment.isPaymentSufficient()) {
            throw new IllegalArgumentException(
                "Cannot generate receipt for insufficient payment."
            );
        }

        this.payment = payment;
        this.orderSummary = orderSummary;
        this.subtotal = subtotal;
        this.tax = tax;
    }

    // Generate receipt details
    public String generateReceiptDetails(){

        String receipt = "================================\n";
        receipt += "         SOLAR BURGER\n";
        receipt += "         PAYMENT RECEIPT\n";
        receipt += "================================\n";

        receipt += orderSummary;

        receipt += "\n--------------------------------\n";

        receipt += String.format( "Subtotal: RM%.2f%n", subtotal );
        receipt += String.format( "Tax (6%%): RM%.2f%n", tax );
        receipt += String.format( "Total amount: Rm%.2f%n", payment.getTotalAmount());
        receipt += String.format( "Amount Paid: RM%.2f%n", payment.getAmountPaid());
        receipt += String.format( "Change: RM%.2f%n", payment.getBalance());

        receipt += "--------------------------------\n";
        receipt += "Payment Successful\n";
        receipt += "Thank you for your purchase!\n";
        receipt += "================================\n";

        return receipt;
    }

    // Accessors 
    public Payment getPayment(){
        return payment;
    }

    public String getOrderSummary() {
        return orderSummary;
    }
}
