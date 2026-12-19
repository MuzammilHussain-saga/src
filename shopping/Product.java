// This file is in the "shopping" package, and it imports Serializable so a Product object can be saved to a file.
package shopping;

import java.io.Serializable;


// ABSTRACTION + ENCAPSULATION + STATIC + FINAL.
// This is an abstract class, so we cannot make a direct Product object; we must make a child like Electronics or Fashion.
// "implements Discountable" means Product follows the Discountable interface contract, so it must give discount logic.
public abstract class Product implements Discountable {
    // A fixed version number for saving/loading objects; "static final" means one shared constant value that never changes.
    private static final long serialVersionUID = 1L;
    // "static" means this counter is shared by all Product objects, so every new product gets the next unique id number.
    private static int nextId = 1; // static: shared by all objects
    // A public constant for the currency text; "static final" means one shared value that can never change.
    public static final String CURRENCY = "Rs."; // final constant

    // Encapsulation: this private field stores the product's unique id; "final" means it is set once and cannot change.
    private final int id;
    // Encapsulation: this private field stores the product's name.
    private String name;
    // Encapsulation: this private field stores the product's price before discount.
    private double price;
    // Encapsulation: this private field stores how many items of this product are available in stock.
    private int stock;
    // Encapsulation: this private field stores the seller's name; "final" means it is set once and cannot change.
    private final String sellerName;

    // Constructor overloading (polymorphism - compile time): same constructor name, but different parameters.
    // This shorter constructor is used when no seller name is given.
    public Product(String name, double price, int stock) {
        // "this(...)" calls the other constructor of this same class, using "Daraz Mall" as the default seller name.
        this(name, price, stock, "Daraz Mall");
    }

    // The main constructor: this runs when a child product object is created with name, price, stock and seller name.
    public Product(String name, double price, int stock, String sellerName) {
        // Give this product the current nextId value, then increase nextId by 1 for the next product.
        this.id = nextId++;
        // Save the given name into this product's name field.
        this.name = name;
        // Save the given price into this product's price field.
        this.price = price;
        // Save the given stock quantity into this product's stock field.
        this.stock = stock;
        // Save the given seller name into this product's sellerName field.
        this.sellerName = sellerName;
    }

    // Getter method: other classes use this to safely read the private id field.
    public int getId() { return id; }
    // Getter method: other classes use this to safely read the private name field.
    public String getName() { return name; }
    // Getter method: other classes use this to safely read the private price field (price before discount).
    public double getPrice() { return price; }
    // Getter method: other classes use this to safely read the private stock field.
    public int getStock() { return stock; }
    // Getter method: other classes use this to safely read the private sellerName field.
    public String getSellerName() { return sellerName; }
    // Setter method: changes the price only if the new price is greater than 0, so a wrong price cannot be saved.
    public void setPrice(double price) { if (price > 0) this.price = price; }
    // Setter method: changes the stock only if the new stock is 0 or more, so stock can never become negative.
    public void setStock(int stock) { if (stock >= 0) this.stock = stock; }

    // Abstract method: each child returns its category.
    // It has no body here, so each child class (Electronics, Fashion, etc.) must write its own getCategory() method.
    public abstract String getCategory(); // each child returns its category

    // This method returns the final price after applying this category's discount.
    public double getFinalPrice() {
        // Call the Discountable interface's default method to calculate the discounted price, and return it.
        return priceAfterDiscount(price);
    }

    // This method reduces stock after a sale; "throws" warns that it may throw an OutOfStockException error.
    public void reduceStock(int qty) throws OutOfStockException {
        // If the customer wants more than the available stock, throw (raise) an exception with an error message and stop here.
        if (qty > stock) throw new OutOfStockException(name + " has only " + stock + " left.");
        // Subtract the sold quantity from the stock.
        stock -= qty;
    }

    // Method overriding: this replaces Java's default toString() so a product prints as one nice readable line.
    @Override public String toString() {
        // Build and return one text line with id, name, final price (rounded, no decimal places), category and stock.
        return id + ". " + name + " - " + CURRENCY + String.format("%.0f", getFinalPrice())
                + " (" + getCategory() + ", stock: " + stock + ")";
    }
}
