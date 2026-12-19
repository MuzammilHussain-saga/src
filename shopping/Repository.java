// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// These imports bring in ready-made Java classes this file needs:
// Serializable lets objects be saved to a file, and java.util gives List and ArrayList.
import java.io.Serializable;
import java.util.*;

// GENERICS: Repository<T> is one class that works for any type T.
// T is a placeholder for a real type, for example Product, Order, or Person.
// So Repository<Product> stores products and Repository<Order> stores orders,
// and we do not need to write a separate storage class for each type.
// It implements Serializable so a repository can be saved to a file and loaded back later.
public class Repository<T> implements Serializable {
    // This is a version number for saving and loading objects from a file.
    // It helps Java check that a saved file still matches this class.
    // "static" means it belongs to the class, and "final" means it never changes.
    private static final long serialVersionUID = 1L;
    // ENCAPSULATION: this list is private, so outside code cannot change it directly.
    // It holds all the stored items of type T, and it starts as an empty ArrayList.
    // "final" means the list itself cannot be replaced, but items can still be added or removed.
    private final List<T> data = new ArrayList<>();

    // This method adds one item of type T to the storage.
    // It returns nothing (void) because its only job is to store the item.
    public void add(T item) {
        // Put the given item at the end of the internal list.
        data.add(item);
    }
    // This method removes one item of type T from the storage.
    // It returns nothing (void) because its only job is to remove the item.
    public void remove(T item) {
        // Remove the given item from the internal list, if it is present.
        data.remove(item);
    }
    // This method gives back all stored items as a list.
    public List<T> getAll() {
        // Return a COPY of the internal list, not the list itself.
        // This protects the private data: outside code can read the copy
        // but cannot change the real stored items through it. This is encapsulation.
        return new ArrayList<>(data);
    }
    // This method tells how many items are stored right now.
    public int size() {
        // Return the number of items currently in the internal list.
        return data.size();
    }
}
