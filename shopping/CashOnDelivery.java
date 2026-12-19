// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// This class is one payment method: pay in cash when the order arrives.
// It implements the Payable interface, so it must provide pay() and getMethodName().
// This is polymorphism: this class can be used anywhere a Payable is needed.
public class CashOnDelivery implements Payable {
    // @Override means this method replaces the pay() method promised in the Payable interface.
    // It receives the amount and returns a message telling the user to pay in cash later.
    @Override public String pay(double amount) {
        // Build and return the message: "Pay" + currency symbol + amount with no decimal places
        // + a note that cash is paid when the order arrives. No money is taken now.
        return "Pay " + Product.CURRENCY + String.format("%.0f", amount) + " in cash when your order arrives.";
    }
    // @Override means this method replaces the getMethodName() method from the Payable interface.
    // It returns the display name of this payment method.
    @Override public String getMethodName() {
        // Return the name "Cash on Delivery" so the program can show it to the user.
        return "Cash on Delivery";
    }
}
