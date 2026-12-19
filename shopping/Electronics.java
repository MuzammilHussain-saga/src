// This file is in the "shopping" package, and it imports Serializable so an Electronics object can be saved to a file.
package shopping;

import java.io.Serializable;


// INHERITANCE + METHOD OVERRIDING: different discount per category.
// "extends Product" means Electronics inherits id, name, price, stock and methods from Product, and adds warranty data.
public class Electronics extends Product {
    // Encapsulation: this private field stores the warranty length in months; "final" means it is set once and cannot change.
    private final int warrantyMonths;
    // Constructor: this runs when a new Electronics object is created with name, price, stock and warranty months.
    public Electronics(String name, double price, int stock, int warrantyMonths) {
        // "super(...)" calls the parent Product constructor to set name, price and stock.
        super(name, price, stock);
        // Save the given warranty months into this product's warrantyMonths field.
        this.warrantyMonths = warrantyMonths;
    }
    // Getter method: other classes use this to safely read the private warrantyMonths field.
    public int getWarrantyMonths() { return warrantyMonths; }
    // Method overriding (polymorphism): this gives the required getCategory() method from abstract Product, returning "Electronics".
    @Override public String getCategory() { return "Electronics"; }
    // Method overriding: this gives the Discountable interface method, so electronics products get a 10% discount.
    @Override public double getDiscountPercent() { return 10; }
}
