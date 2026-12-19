// This file is in the "shopping" package, so it can use the other shopping classes easily.
package shopping;


// INHERITANCE: "extends Person" means Admin inherits name, email, password and methods from Person.
public class Admin extends Person {
    // Constructor: this runs when a new Admin object is created with name, email and password.
    public Admin(String name, String email, String password) {
        // "super(...)" calls the parent Person constructor to set name, email and password.
        super(name, email, password);
    }
    // Method overriding (polymorphism): this gives the required getRole() method from abstract Person, returning "Admin".
    @Override public String getRole() { return "Admin"; }
}
