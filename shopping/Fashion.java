// This file is in the "shopping" package, and it imports Serializable so a Fashion object can be saved to a file.
package shopping;

import java.io.Serializable;


// INHERITANCE + METHOD OVERRIDING: different discount per category.
// "extends Product" means Fashion inherits id, name, price, stock and methods from Product, and adds a size.
public class Fashion extends Product {
    // Encapsulation: this private field stores the clothing size, like "M" or "L"; "final" means it is set once and cannot change.
    private final String size;
    // Constructor: this runs when a new Fashion object is created with name, price, stock and size.
    public Fashion(String name, double price, int stock, String size) {
        // "super(...)" calls the parent Product constructor to set name, price and stock.
        super(name, price, stock);
        // Save the given size into this product's size field.
        this.size = size;
    }
    // Getter method: other classes use this to safely read the private size field.
    public String getSize() { return size; }
    // Method overriding (polymorphism): this gives the required getCategory() method from abstract Product, returning "Fashion".
    @Override public String getCategory() { return "Fashion"; }
    // Method overriding: this gives the Discountable interface method, so fashion products get a 25% discount.
    @Override public double getDiscountPercent() { return 25; }
}
