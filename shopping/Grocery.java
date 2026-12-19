// This file is in the "shopping" package, and it imports Serializable so a Grocery object can be saved to a file.
package shopping;

import java.io.Serializable;


// INHERITANCE + METHOD OVERRIDING: different discount per category.
// "extends Product" means Grocery inherits id, name, price, stock and methods from Product.
public class Grocery extends Product {
    // Constructor: this runs when a new Grocery object is created; "super(...)" calls the parent Product constructor to set name, price and stock.
    public Grocery(String name, double price, int stock) { super(name, price, stock); }
    // Method overriding (polymorphism): this gives the required getCategory() method from abstract Product, returning "Grocery".
    @Override public String getCategory() { return "Grocery"; }
    // Method overriding: this gives the Discountable interface method, so grocery products get a 5% discount.
    @Override public double getDiscountPercent() { return 5; }
}
