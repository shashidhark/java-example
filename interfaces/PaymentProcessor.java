// 1. Design the Payment interface
interface Payment {
    void makePayment(double amount);
}

// 2. Implement Payment in CreditCardPayment
class CreditCardPayment implements Payment {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void makePayment(double amount) {
        System.out.println("Processing Credit Card payment of ₹" + amount 
                + " using card ending in " + cardNumber.substring(cardNumber.length() - 4) + ".");
    }
}

// 3. Implement Payment in UPIPayment
class UPIPayment implements Payment {
    private String upiId;

    public UPIPayment(String upiId) {
        this.upiId = upiId;
    }

    public void makePayment(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount 
                + " via UPI ID: " + upiId + ".");
    }
}

// 4. Demonstrate runtime polymorphism using an interface reference
public class PaymentProcessor {
    public static void main(String[] args) {
        // Declare a single interface reference
        Payment paymentMethod;

        // Point the interface reference to a CreditCardPayment object
        paymentMethod = new CreditCardPayment("4532-8901-2345-6789");
        paymentMethod.makePayment(2500.00);  // Executes CreditCardPayment's version

        // Reassign the same interface reference to a UPIPayment object
        paymentMethod = new UPIPayment("rohan@okicici");
        paymentMethod.makePayment(750.50);   // Executes UPIPayment's version
    }
}