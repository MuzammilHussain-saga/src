// This file is in the "shopping" package, so it can use the other shopping classes easily.
package shopping;


// INHERITANCE: "extends Person" means Seller inherits name, email, password and methods from Person, and adds a shop name.
public class Seller extends Person {
    // Encapsulation: this private field stores the seller's shop name; "final" means it is set once and cannot change.
    private final String shopName;
    // Constructor: this runs when a new Seller object is created with name, email, password and shop name.
    public Seller(String name, String email, String password, String shopName) {
        // "super(...)" calls the parent Person constructor to set name, email and password.
        super(name, email, password);
        // Save the given shop name into this seller's shopName field.
        this.shopName = shopName;
    }
    // Getter method: other classes use this to safely read the private shopName field.
    public String getShopName() { return shopName; }
    // Method overriding (polymorphism): this gives the required getRole() method from abstract Person, returning "Seller".
    @Override public String getRole() { return "Seller"; }
    // Method overriding: this replaces Person's displayInfo() so a seller also shows the shop name.
    @Override public String displayInfo() {
        // "super.displayInfo()" reuses the parent method's text, then we add the shop name at the end and return it.
        return super.displayInfo() + " - Shop: " + shopName;
    }
}
