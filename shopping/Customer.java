// This file is in the "shopping" package, so it can use the other shopping classes easily.
package shopping;


// INHERITANCE: Customer, Admin and Seller extend Person.
// "extends Person" means Customer inherits name, email, password and methods from Person, and adds its own extra data.
public class Customer extends Person {
    // Encapsulation: this private field stores the customer's delivery address.
    private String address;
    // Encapsulation: this private field stores the customer's phone number.
    private String phone;
    // COMPOSITION: Customer HAS-A Cart.
    // "final" means this cart reference is set once in the constructor and cannot be replaced later.
    private final Cart cart; // COMPOSITION: Customer HAS-A Cart

    // Constructor: this runs when a new Customer object is created with name, email, password, address and phone.
    public Customer(String name, String email, String password, String address, String phone) {
        // "super(...)" calls the parent Person constructor to set name, email and password (inheritance).
        super(name, email, password); // super keyword
        // Save the given address into this customer's address field.
        this.address = address;
        // Save the given phone number into this customer's phone field.
        this.phone = phone;
        // Create a new empty shopping cart for this customer (composition: the cart belongs to this customer).
        this.cart = new Cart();
    }

    // Getter method: other classes use this to safely read the private address field.
    public String getAddress() { return address; }
    // Getter method: other classes use this to safely read the private phone field.
    public String getPhone() { return phone; }
    // Getter method: returns this customer's cart, so other classes can add products to it or check it out.
    public Cart getCart() { return cart; }

    // Method overriding (polymorphism): this gives the required getRole() method from abstract Person, returning "Customer".
    @Override public String getRole() { return "Customer"; }
}
