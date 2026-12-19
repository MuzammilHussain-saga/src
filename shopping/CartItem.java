// This package groups all shopping classes together, so they can easily use each other.
package shopping;

// Import block: bring in ready-made Java classes we need below (Serializable for saving to file, util for collections).
import java.io.Serializable;
import java.util.*;


// COMPOSITION + COLLECTIONS (ArrayList, HashMap) + ENCAPSULATION
// This class is one line inside a cart: one product + how many of it. It implements Serializable so a cart can be saved in the database file and loaded again later.
public class CartItem implements Serializable {
    // serialVersionUID is a version number for saving/loading objects (serialization); static means it belongs to the class, final means it never changes.
    private static final long serialVersionUID = 1L;
    // Encapsulation + composition: private hides this field from other classes, and CartItem HAS-A Product object inside it. final means the product cannot be replaced after creation.
    private final Product product;
    // Encapsulation: private quantity, so other classes must use the getter/setter below instead of changing it directly.
    private int quantity;

    // Constructor: it runs when we write new CartItem(...), and it sets the starting values of this object.
    public CartItem(Product product, int quantity) {
        // this.product means the field of this object; store the product that was passed in.
        this.product = product;
        // Store how many pieces of this product the customer wants.
        this.quantity = quantity;
    }
    // Getter (encapsulation): safely give the product to other classes, without letting them change the field.
    public Product getProduct() { return product; }
    // Getter (encapsulation): safely give the quantity to other classes.
    public int getQuantity() { return quantity; }
    // Setter (encapsulation): the controlled way to change quantity, for example when the customer adds the same product again.
    public void setQuantity(int quantity) { this.quantity = quantity; }
    // Calculate this line's price: final price of one product (with any discount) multiplied by quantity. This is used for the cart total.
    public double getSubtotal() { return product.getFinalPrice() * quantity; }
}
