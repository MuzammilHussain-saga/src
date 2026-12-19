// This file is in the "shopping" package, and it imports Serializable so objects using this interface can be saved to a file.
package shopping;

import java.io.Serializable;


// INTERFACE: a contract. Any class implementing it must give discount logic.
// An interface only says WHAT methods a class must have, not HOW they work; "extends Serializable" also allows saving to a file.
public interface Discountable extends Serializable {
    // Abstract interface method: every implementing class must write this method to return its discount percent, like 10 for 10%.
    double getDiscountPercent();
    // Default method: the interface gives a ready-made method body, so implementing classes get it free and may override it if needed.
    default double priceAfterDiscount(double price) { // default method
        // Calculate the price after removing the discount percent, and return the final price.
        return price - (price * getDiscountPercent() / 100.0);
    }
}
