// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// This class is one payment method: pay with JazzCash, a mobile money service.
// It implements the Payable interface, so it must provide pay() and getMethodName().
// This is polymorphism: this class can be used anywhere a Payable is needed.
public class JazzCashPayment implements Payable {
    // ENCAPSULATION: this field is private, so only this class can touch it directly.
    // It stores the mobile number linked to the user's JazzCash account.
    // "final" means once it is set in the constructor, it cannot be changed.
    private final String mobile;
    // This is the constructor. It runs when a new JazzCashPayment object is created.
    // It receives the user's JazzCash mobile number.
    public JazzCashPayment(String mobile) {
        // Save the received mobile number into this object's field.
        // "this.mobile" means the field, and "mobile" alone means the value that was passed in.
        this.mobile = mobile;
    }
    // @Override means this method replaces the pay() method promised in the Payable interface.
    // It receives the amount and returns a message saying the JazzCash payment is done.
    @Override public String pay(double amount) {
        // Build and return the message: "Paid" + currency symbol + amount with no decimal places
        // + "by JazzCash" + the mobile number in brackets, so the user knows which account was used.
        return "Paid " + Product.CURRENCY + String.format("%.0f", amount) + " by JazzCash (" + mobile + ").";
    }
    // @Override means this method replaces the getMethodName() method from the Payable interface.
    // It returns the display name of this payment method.
    @Override public String getMethodName() {
        // Return the name "JazzCash" so the program can show it to the user.
        return "JazzCash";
    }
}
