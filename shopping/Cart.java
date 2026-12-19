// This package groups all shopping classes together, so they can easily use each other.
package shopping;

// Import block: Serializable lets the cart be saved to file; java.util gives collections like Map, HashMap, List and ArrayList.
import java.io.Serializable;
import java.util.*;


// This class is the customer's shopping cart. It implements Serializable so the cart can be saved in the database and restored when the app opens again.
public class Cart implements Serializable {
    // serialVersionUID is a version number for saving/loading objects (serialization); static = belongs to class, final = never changes.
    private static final long serialVersionUID = 1L;
    // Encapsulation + collections + composition: private HashMap stores cart items, using product id as the key for fast finding. Cart HAS-A many CartItem objects.
    private final Map<Integer, CartItem> items = new HashMap<>();

    // METHOD OVERLOADING: same name, different parameters
    // This version takes only a product, so it adds just 1 piece. It can throw OutOfStockException if stock is not enough (exception handling).
    public void addItem(Product product) throws OutOfStockException {
        // Call the other addItem method below with quantity 1, so we do not repeat the same logic twice.
        addItem(product, 1);
    }

    // Method overloading: same name addItem, but this version also takes a quantity. throws means the caller must handle the out-of-stock problem.
    public void addItem(Product product, int quantity) throws OutOfStockException {
        // Look in the HashMap by product id: if this product is already in the cart, existing will hold it, otherwise it will be null (nothing).
        CartItem existing = items.get(product.getId());
        // Calculate the new total quantity: newly added quantity + old quantity if it was already in cart, else + 0. The ? : part is a short if-else.
        int newQty = quantity + (existing == null ? 0 : existing.getQuantity());
        // Check: if the customer wants more than the available stock, we must stop and warn them.
        if (newQty > product.getStock()) {
            // Throw a custom exception with a clear message, so the GUI can show this error to the user (exception handling).
            throw new OutOfStockException(product.getName() + " has only " + product.getStock() + " in stock.");
        }
        // If this product was not in the cart before, create a new CartItem and put it in the HashMap with product id as key.
        if (existing == null) items.put(product.getId(), new CartItem(product, quantity));
        // Otherwise the product is already in cart, so only update its quantity instead of adding a duplicate line.
        else existing.setQuantity(newQty);
    }

    // Remove one product from the cart using its id as the HashMap key.
    public void removeItem(int productId) { items.remove(productId); }
    // Empty the whole cart, for example after a successful checkout/order.
    public void clear() { items.clear(); }
    // Return true if there is nothing in the cart; checkout uses this to stop an empty order.
    public boolean isEmpty() { return items.isEmpty(); }
    // Return all cart items as a List (ArrayList collection), because lists are easy to loop through and show in the GUI.
    public List<CartItem> getItems() { return new ArrayList<>(items.values()); }

    // Calculate the total bill amount of the whole cart.
    public double getTotal() {
        // Start the total from 0, then we will keep adding each item's subtotal.
        double total = 0;
        // For-each loop over all values in the HashMap: add each item's subtotal (price x quantity) into total.
        for (CartItem item : items.values()) total += item.getSubtotal();
        // Give back the final total amount to the caller.
        return total;
    }

    // Calculate total number of pieces in the cart, for example to show a cart count/badge.
    public int getTotalQuantity() {
        // Start counting from 0.
        int total = 0;
        // For-each loop: add each item's quantity into the total count.
        for (CartItem item : items.values()) total += item.getQuantity();
        // Give back the final total number of pieces.
        return total;
    }
}
