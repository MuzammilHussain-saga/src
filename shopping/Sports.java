// This file is in the "shopping" package, and it imports Serializable so a Sports object can be saved to a file.
package shopping;

import java.io.Serializable;


// INHERITANCE + METHOD OVERRIDING: different discount per category.
// "extends Product" means Sports inherits id, name, price, stock and methods from Product.
public class Sports extends Product {
    // Constructor: this runs when a new Sports object is created; "super(...)" calls the parent Product constructor to set name, price and stock.
    public Sports(String name, double price, int stock) { super(name, price, stock); }
    // Method overriding (polymorphism): this gives the required getCategory() method from abstract Product, returning "Sports".
    @Override public String getCategory() { return "Sports"; }
    // Method overriding: this gives the Discountable interface method, so sports products get a 15% discount.
    @Override public double getDiscountPercent() { return 15; }
}
