// This file is in the "shopping" package, and it imports Serializable so a Person object can be saved to a file.
package shopping;

import java.io.Serializable;

// ABSTRACTION + ENCAPSULATION: abstract class, private fields, getters/setters.
// This is an abstract class, so we cannot make a direct Person object; we must make a child like Customer, Admin or Seller.
// "implements Serializable" means a Person object can be converted into bytes and saved to a file.
public abstract class Person implements Serializable {
    // A fixed version number for saving/loading objects; "static final" means one shared constant value that never changes.
    private static final long serialVersionUID = 1L;
    // Encapsulation: this private field stores the person's name, and only this class can access it directly.
    private String name;
    // Encapsulation: this private field stores the person's email, which is also used for login.
    private String email;
    // Encapsulation: this private field stores the person's password, kept hidden from other classes.
    private String password;

    // Constructor: this runs when a child object (Customer/Admin/Seller) is created, to set the common Person data.
    public Person(String name, String email, String password) {
        // "this.name" means the field of this object, so we copy the given name into the field.
        this.name = name;
        // Copy the given email into this object's email field.
        this.email = email;
        // Copy the given password into this object's password field.
        this.password = password;
    }

    // Getter method: other classes use this to safely read the private name field (encapsulation).
    public String getName() { return name; }
    // Getter method: other classes use this to safely read the private email field.
    public String getEmail() { return email; }
    // Setter method: other classes use this to safely change the private name field.
    public void setName(String name) { this.name = name; }

    // Getter method: returns the saved password, for example when account data needs to be stored.
    public String getPassword() { return password; }
    // This method checks if a typed password is correct, and returns true or false.
    public boolean checkPassword(String password) {
        // Compare the saved password with the typed password; "equals" checks if two Strings have the same text.
        return this.password.equals(password);
    }

    // Abstract method: every child MUST implement it (polymorphism).
    // It has no body here, so each child class must write its own getRole() method.
    public abstract String getRole();

    // Method overriding: children change this behaviour.
    // This method returns one line of information about the person, and a child class can override (replace) it.
    public String displayInfo() {
        // Join the role, name and email into one text line and return it; getRole() will run the child's version (polymorphism).
        return getRole() + ": " + name + " (" + email + ")";
    }
}
