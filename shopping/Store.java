// This package groups all shopping classes together, so they can easily use each other.
package shopping;

// Import block: Database class for saving/loading data, java.io for file handling, java.util for collections like List/ArrayList.
import database.Database;
import java.io.*;
import java.util.*;

// Main business logic: aggregation of products, users and orders
// This is the central class of the shop: it holds all products, users and orders and does login, register, search and checkout. Serializable lets the whole store be saved to a file.
public class Store implements Serializable {
    // serialVersionUID is a version number for saving/loading objects (serialization); static = belongs to class, final = never changes.
    private static final long serialVersionUID = 1L;
    // Encapsulation + generics + aggregation: private Repository that stores only Product objects; Store HAS-A collection of products.
    private final Repository<Product> products = new Repository<>();
    // Private Repository that stores only Person objects (customers, sellers, admins); generics <Person> keeps the type safe.
    private final Repository<Person> users = new Repository<>();
    // Private Repository that stores only Order objects, so all past orders stay in one place.
    private final Repository<Order> orders = new Repository<>();

    // Constructor: runs when a new Store is created, and prepares the starting demo products.
    public Store() {
        // Fill the store with the 15 demo products by calling the seedData method below.
        seedData();
    }

    // DATABASE: load saved data if it exists, otherwise create fresh demo data
    // static method: we can call Store.loadOrCreate() without first making a Store object. This decides: restore old data, or start fresh.
    public static Store loadOrCreate() {
        // Try to load the previously saved store from the database file (file handling).
        Store saved = Database.load();
        // If saved data was found (not null), we should use it so accounts, carts and orders are not lost.
        if (saved != null) {
            // Print a message in the console to confirm old data was restored.
            System.out.println("Database loaded: accounts, carts and orders restored.");
            // Give back the restored store and stop here; do not create demo data again.
            return saved;
        }
        // No saved data exists (first run), so create a brand new store with demo products.
        Store fresh = new Store();
        // Save this fresh store to the database file immediately, so next time it can be loaded.
        fresh.save();
        // Give back the new fresh store to the caller (Main).
        return fresh;
    }

    // Call this after every change so nothing is lost when the app closes
    // Save the current state of this whole store object into the database file.
    public void save() {
        // Database.save writes this store (products, users, orders, carts) to file using serialization.
        Database.save(this);
    }

    // Private helper method: only Store itself uses it, to add the starting demo products (encapsulation of internal work).
    private void seedData() {
        // No demo accounts: users create their own account at startup

        // 15 demo products: not too few, not too many - best for teacher demonstration
        // Mobile phones / Electronics
        // Add a Samsung phone product: name, price, stock 20, warranty 12 months. Electronics is a subclass of Product (inheritance).
        products.add(new Electronics("Samsung Galaxy A55 5G - 256GB", 119999, 20, 12));
        // Add an iPhone product with price, stock 10 and 12 months warranty.
        products.add(new Electronics("iPhone 15 - 128GB", 289999, 10, 12));
        // Add a Xiaomi Redmi phone product with price, stock 35 and 12 months warranty.
        products.add(new Electronics("Xiaomi Redmi Note 13 - 128GB", 54999, 35, 12));
        // Add wireless earbuds as an Electronics product with stock 50.
        products.add(new Electronics("Wireless Earbuds Pro", 4999, 50, 12));
        // Add a smart watch as an Electronics product with stock 30.
        products.add(new Electronics("Smart Watch Series 8", 8999, 30, 12));
        // Fashion: shirts, shoes, clothes
        // Add a men's formal shirt as a Fashion product: price, stock 80, size L. Fashion is a subclass of Product (inheritance).
        products.add(new Fashion("Men's Formal Shirt - White", 2499, 80, "L"));
        // Add a men's black hoodie as a Fashion product, size L.
        products.add(new Fashion("Men's Hoodie - Black", 2999, 60, "L"));
        // Add running shoes as a Fashion product, shoe size 42.
        products.add(new Fashion("Running Shoes", 7999, 40, "42"));
        // Add white sneakers as a Fashion product, shoe size 43.
        products.add(new Fashion("Sneakers - White", 5999, 55, "43"));
        // Add a women's kurti as a Fashion product, size M.
        products.add(new Fashion("Women's Kurti - Summer", 3499, 45, "M"));
        // Sports equipment
        // Add a football as a Sports product: price and stock 70. Sports is a subclass of Product (inheritance).
        products.add(new Sports("Football - Size 5", 1999, 70));
        // Add a cricket bat as a Sports product with stock 15.
        products.add(new Sports("Cricket Bat - English Willow", 12999, 15));
        // Add a dumbbell set as a Sports product with stock 25.
        products.add(new Sports("Dumbbell Set 10kg", 5999, 25));
        // Grocery
        // Add basmati rice as a Grocery product: price and stock 200. Grocery is a subclass of Product (inheritance).
        products.add(new Grocery("Basmati Rice 5kg", 1899, 200));
        // Add cooking oil as a Grocery product with stock 150; this completes the 15 demo products.
        products.add(new Grocery("Cooking Oil 5 Litre", 2899, 150));
    }

    // Login check: find a user with matching email and password. throws means wrong login is reported by a custom exception (exception handling).
    public Person login(String email, String password) throws InvalidLoginException {
        // For-each loop: check every registered user one by one.
        for (Person user : users.getAll()) {
            // If email matches (ignoring capital/small letters) AND password is correct, this is the right user.
            if (user.getEmail().equalsIgnoreCase(email) && user.checkPassword(password)) {
                // Give back this logged-in user; the GUI will open the correct screen for their role.
                return user;
            }
        }
        // No user matched, so throw a custom exception with a clear message for the GUI to show.
        throw new InvalidLoginException("Wrong email or password. Try again.");
    }

    // Helper method: check whether an email is already registered, so two accounts cannot use the same email.
    public boolean emailExists(String email) {
        // For-each loop over all registered users.
        for (Person user : users.getAll()) {
            // If any user's email matches (ignoring capital/small letters), the email is already taken, so return true at once.
            if (user.getEmail().equalsIgnoreCase(email)) return true;
        }
        // Loop finished with no match, so this email is free to use.
        return false;
    }

    // Create a new account (Customer, Seller or Admin) and save it in the database
    // Register method: creates the correct type of Person based on role (polymorphism). throws reports bad input by exception.
    public Person register(String role, String name, String email, String password,
                           String address, String phone) throws InvalidLoginException {
        // Validation: if name, email or password is empty (trim removes extra spaces), the account cannot be created.
        if (name.trim().isEmpty() || email.trim().isEmpty() || password.isEmpty()) {
            // Throw a custom exception explaining what is missing, so the GUI can warn the user.
            throw new InvalidLoginException("Name, email and password are required.");
        }
        // Check for duplicate email using the helper method above.
        if (emailExists(email)) {
            // Throw an exception telling the user to login instead of making a second account.
            throw new InvalidLoginException("This email already has an account. Please login.");
        }
        // Declare a Person variable first; its real object type (Admin/Seller/Customer) is decided just below. This is polymorphism: one parent type, many child types.
        Person person;
        // If the chosen role is Admin, create an Admin object (subclass of Person).
        if (role.equals("Admin")) person = new Admin(name, email, password);
        // Else if role is Seller, create a Seller object and give the shop a name based on the person's name.
        else if (role.equals("Seller")) person = new Seller(name, email, password, name + "'s Shop");
        // Otherwise treat them as a normal Customer, who also needs address and phone for delivery.
        else person = new Customer(name, email, password, address, phone);
        // Add the newly created person into the users repository/collection.
        users.add(person);
        // Save the store to the database file so this new account is permanent.
        save(); // DATABASE: account saved permanently
        // Give back the created person, so the GUI can log them in directly.
        return person;
    }

    // Shortcut method to register only a Customer; it reuses register() above instead of repeating code.
    public Customer registerCustomer(String name, String email, String password, String address, String phone) {
        // Try block (exception handling): attempt registration, because register() can throw InvalidLoginException.
        try {
            // Call register with role Customer, and cast (convert) the returned Person back to Customer type.
            return (Customer) register("Customer", name, email, password, address, phone);
        // Catch block: if registration failed, catch the exception here instead of crashing.
        } catch (InvalidLoginException e) {
            // Re-throw as an unchecked IllegalStateException with the same message, because this shortcut method does not declare throws.
            throw new IllegalStateException(e.getMessage());
        }
    }

    // Get only the orders that belong to one given customer, for showing their order history.
    public List<Order> getOrdersFor(Customer customer) {
        // Create an empty ArrayList (collection) to collect matching orders.
        List<Order> result = new ArrayList<>();
        // For-each loop over all orders in the store.
        for (Order order : orders.getAll()) {
            // If this order's customer email matches the given customer's email, this order belongs to them.
            if (order.getCustomer().getEmail().equalsIgnoreCase(customer.getEmail())) {
                // Add this matching order into the result list.
                result.add(order);
            }
        }
        // Give back the list of this customer's orders (it may be empty if they never ordered).
        return result;
    }

    // Getter: give the list of all products, so the GUI can show them.
    public List<Product> getAllProducts() { return products.getAll(); }
    // Getter: give the list of all orders, for example for an admin view.
    public List<Order> getAllOrders() { return orders.getAll(); }

    // Search by name OR category. Example: "sports" shows all sports items,
    // "mobile" or "phone" shows mobile phones, "football" shows the football.
    // Search method: returns only products matching the keyword typed by the user.
    public List<Product> searchProducts(String keyword) {
        // Convert the keyword to small letters, so search works whether user types Sports, SPORTS or sports.
        String word = keyword.toLowerCase();
        // Create an empty ArrayList to collect matching products.
        List<Product> result = new ArrayList<>();
        // For-each loop: check every product in the store one by one.
        for (Product p : products.getAll()) {
            // Check if the product name contains the searched word (both in small letters for fair matching).
            boolean nameMatch = p.getName().toLowerCase().contains(word);
            // Check if the product category contains the searched word, for example searching sports.
            boolean categoryMatch = p.getCategory().toLowerCase().contains(word);
            // Special help: if user searches mobile or phone, match the three phone products by their brand names in the product name.
            boolean mobileMatch = (word.equals("mobile") || word.equals("phone"))
                    && (p.getName().contains("Galaxy") || p.getName().contains("iPhone")
                        || p.getName().contains("Redmi"));
            // If ANY of the three checks is true, this product matches the search, so add it to results.
            if (nameMatch || categoryMatch || mobileMatch) result.add(p);
        }
        // Give back all matching products to show in the GUI.
        return result;
    }

    // Filter method: return only products of one category, for category buttons in the GUI.
    public List<Product> filterByCategory(String category) {
        // If user chose All, simply return every product without filtering.
        if (category.equals("All")) return getAllProducts();
        // Create an empty ArrayList to collect products of the chosen category.
        List<Product> result = new ArrayList<>();
        // For-each loop over all products.
        for (Product p : products.getAll()) {
            // If this product's category exactly equals the chosen category, add it to results.
            if (p.getCategory().equals(category)) result.add(p);
        }
        // Give back the filtered product list.
        return result;
    }

    // Admin / Seller: add product (method overloading)
    // Add an already-created Product object to the store, then save to database so it stays after restart.
    public void addProduct(Product product) { products.add(product); save(); }

    // Create a new product from simple details given by Admin/Seller, choosing the correct subclass by category, then save it.
    public Product createProduct(String category, String name, double price, int stock) {
        // Declare a Product variable; its real type is decided in the switch below (polymorphism).
        Product product;
        // Switch checks the category text and jumps to the matching case.
        switch (category) {
            // Category Electronics: create an Electronics object with 12 months warranty, then break stops the switch.
            case "Electronics": product = new Electronics(name, price, stock, 12); break;
            // Category Fashion: create a Fashion object with default size M, then break.
            case "Fashion":     product = new Fashion(name, price, stock, "M"); break;
            // Category Grocery: create a Grocery object, then break.
            case "Grocery":     product = new Grocery(name, price, stock); break;
            // Any other category: by default create a Sports object, then break.
            default:            product = new Sports(name, price, stock); break;
        }
        // Add the newly created product into the products repository/collection.
        products.add(product);
        // Save the store to database so the new product is permanent.
        save(); // DATABASE: new product saved
        // Give back the created product, so the GUI can confirm/show it.
        return product;
    }

    // Checkout: turn the customer's cart into a real order and take payment. throws reports empty cart or out-of-stock by exceptions.
    public Order checkout(Customer customer, Payable payment)
            throws EmptyCartException, OutOfStockException {
        // Get this customer's cart object (composition: Customer HAS-A Cart).
        Cart cart = customer.getCart();
        // If the cart is empty, stop checkout by throwing a custom exception with a clear message.
        if (cart.isEmpty()) throw new EmptyCartException("Your cart is empty.");

        // Reduce stock first (throws if not enough)
        // For-each loop over every item in the cart, to reduce stock for each bought product.
        for (CartItem item : cart.getItems()) {
            // Reduce this product's stock by the bought quantity; if stock is not enough this throws OutOfStockException.
            item.getProduct().reduceStock(item.getQuantity());
        }

        // Calculate the total bill amount from the cart.
        double total = cart.getTotal();
        // Take payment through the Payable interface: the real object may be cash, card or JazzCash, but we call pay() the same way (polymorphism/interface).
        String paymentMessage = payment.pay(total); // polymorphism
        // Create the Order object with customer, bought items, total, and payment method name plus its message.
        Order order = new Order(customer, cart.getItems(), total,
                payment.getMethodName() + " - " + paymentMessage);
        // Add this new order into the orders repository/collection.
        orders.add(order);
        // Also write this order's receipt into the orders.txt file (file handling).
        saveOrderToFile(order);
        // Clear the cart now, because those items have been bought.
        cart.clear();
        // Save everything to database: new order, reduced stock and empty cart.
        save(); // DATABASE: order + reduced stock + empty cart saved
        // Give back the completed order, so the GUI can show the receipt/success message.
        return order;
    }

    // FILE HANDLING: save every order receipt in orders.txt
    // Private helper: append one order receipt to a text file, as a simple permanent record.
    private void saveOrderToFile(Order order) {
        // Try-with-resources (exception handling + file handling): open orders.txt in append mode (true = add at end, do not erase old orders); Java closes the file automatically.
        try (FileWriter writer = new FileWriter("orders.txt", true)) {
            // Write the full receipt text of this order into the file.
            writer.write(order.getReceipt());
            // Write an empty line after the receipt, so receipts stay separate and easy to read.
            writer.write("\n");
        // Catch block: if writing the file fails (IOException), handle it here instead of crashing the app.
        } catch (IOException e) {
            // Print the error message in console so we know saving the receipt failed.
            System.out.println("Could not save order: " + e.getMessage());
        }
    }
}
