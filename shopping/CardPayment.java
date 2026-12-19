// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// This class is one payment method: pay by debit or credit card.
// It implements the Payable interface, so it must provide pay() and getMethodName().
// This is polymorphism: this class can be used anywhere a Payable is needed.
public class CardPayment implements Payable {
    // ENCAPSULATION: this field is private, so only this class can touch it directly.
    // It stores only the last 4 digits of the card, which is safer than storing the full number.
    // "final" means once it is set in the constructor, it cannot be changed.
    private final String cardLast4;
    // This is the constructor. It runs when a new CardPayment object is created.
    // It receives the last 4 digits of the user's card.
    public CardPayment(String cardLast4) {
        // Save the received last 4 digits into this object's field.
        // "this.cardLast4" means the field, and "cardLast4" alone means the value that was passed in.
        this.cardLast4 = cardLast4;
    }
    // @Override means this method replaces the pay() method promised in the Payable interface.
    // It receives the amount and returns a message saying the card payment is done.
    @Override public String pay(double amount) {
        // Build and return the message: "Paid" + currency symbol + amount with no decimal places
        // + "by card ending" + the last 4 digits, so the user knows which card was used.
        return "Paid " + Product.CURRENCY + String.format("%.0f", amount) + " by card ending " + cardLast4 + ".";
    }
    // @Override means this method replaces the getMethodName() method from the Payable interface.
    // It returns the display name of this payment method.
    @Override public String getMethodName() {
        // Return the name "Debit/Credit Card" so the program can show it to the user.
        return "Debit/Credit Card";
    }
}
