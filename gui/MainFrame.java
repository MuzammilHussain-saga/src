// Package and imports: this file is in the gui package (all windows/screens live here).
// We import shopping classes (Store, Person, Product, Cart, Order, payments), Swing for GUI, AWT for layout/colour/font, and List for lists of products/orders.
package gui;

import shopping.*;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// GUI PACKAGE - the shop window. Simple beginner-friendly Swing code.
//
// How it works (like a typical Daraz app):
// 1. At first NO products are shown. Only a search bar and category buttons.
// 2. Type in search (example: "sports" or "football") and click Search,
//    OR click a category button (Electronics, Fashion, Grocery, Sports).
// 3. Only matching products appear, each with its own
//    "Add to Cart" and "Buy Now" buttons.
// Class: MainFrame is the main shop window. It extends JFrame, so it IS a Swing window (inheritance).
public class MainFrame extends JFrame {

    // Field: the Store holds all users, products and orders. final means it is set once in the constructor.
    private final Store store;
    // Field: the user who is logged in now. Person is the parent type, so it can hold Customer, Seller or Admin (polymorphism).
    private final Person currentUser;

    // Field: the search text box, 25 characters wide, where the user types a keyword like "sports".
    private final JTextField searchField = new JTextField(25);
    // Field: the Cart button. Its text changes to show how many items are in the cart, for example "Cart (2)".
    private final JButton cartButton = new JButton("Cart (0)");
    // Field: the panel (box) where product rows are added after a search or category click. It starts empty.
    private final JPanel productPanel = new JPanel(); // products are added here
    // Field: a centred message label at the bottom. It guides the user and later shows "3 product(s) found." etc.
    private final JLabel messageLabel = new JLabel(
            "Search for a product, or choose a category above.", SwingConstants.CENTER);

    // Field: constant Daraz orange colour. static = belongs to the class. final = cannot change. Used for top bar and buttons.
    private static final Color DARAZ_ORANGE = new Color(0xF5, 0x72, 0x24);

    // Constructor: runs when MainFrame is created after login. It receives the Store and the logged-in user and builds the window.
    public MainFrame(Store store, Person currentUser) {
        // Call the parent JFrame constructor with the window title shown at the top.
        super("Daraz - Shopping Management System");
        // Save the given Store into this object's field. this means "this object", to separate field from parameter.
        this.store = store;
        // Save the logged-in user into this object's field, so all methods know who is using the shop.
        this.currentUser = currentUser;

        // Close the whole program when this window's X button is clicked.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Set window size: 900 pixels wide and 650 pixels tall, big enough for product rows.
        setSize(900, 650);
        // Put the window in the centre of the screen. null means centre.
        setLocationRelativeTo(null);
        // Use BorderLayout: NORTH (top), CENTER, SOUTH areas, with 10 pixel gaps.
        setLayout(new BorderLayout(10, 10));

        // Build the top bar (logo, search, buttons) and put it at the top (NORTH) of the window.
        add(makeTopBar(), BorderLayout.NORTH);
        // Build the centre area (categories and products) and put it in the CENTER of the window.
        add(makeCenter(), BorderLayout.CENTER);

        // Update the Cart button text so it shows the correct saved cart count right at the start.
        updateCartButton();
        // NOTE: we do NOT show all products here. They stay hidden
        // until the user searches or clicks a category.
    }

    // Orange top bar: logo, search, cart, account, orders, logout
    // Method: build and return the top bar panel. Returning a JPanel keeps the constructor clean (separation of work).
    private JPanel makeTopBar() {
        // Make the top panel. FlowLayout puts parts in a row from the left, with 10 pixel gaps.
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        // Paint the top bar background Daraz orange, like the real Daraz app.
        top.setBackground(DARAZ_ORANGE);

        // Make the "daraz" logo label. The two spaces add a little left padding.
        JLabel logo = new JLabel("  daraz");
        // Make logo text Arial, bold, size 28, so it looks like a logo.
        logo.setFont(new Font("Arial", Font.BOLD, 28));
        // Make logo text white, so it is clear on orange.
        logo.setForeground(Color.WHITE);
        // Put the logo into the top bar.
        top.add(logo);

        // Set a tooltip: small hint text shown when the mouse stays on the search box.
        searchField.setToolTipText("Search: sports, football, mobile, shirt...");
        // Put the search box into the top bar.
        top.add(searchField);

        // Make the Search button next to the search box.
        JButton searchButton = new JButton("Search");
        // Event handling: when Search is clicked, run search(). This ActionListener is written as a lambda (e -> ...).
        searchButton.addActionListener(e -> search());
        // Put the Search button into the top bar.
        top.add(searchButton);
        // Pressing Enter in the search box also searches
        // Event handling: pressing Enter inside the search box also runs search(), like a typical app.
        searchField.addActionListener(e -> search());

        // Make a welcome label with the logged-in user's name and role, for example "Welcome, Ali (Customer)".
        JLabel welcome = new JLabel("Welcome, " + currentUser.getName()
                + " (" + currentUser.getRole() + ")");
        // Make welcome text white, so it is clear on the orange top bar.
        welcome.setForeground(Color.WHITE);
        // Put the welcome label into the top bar.
        top.add(welcome);

        // Event handling: when the Cart button is clicked, open the cart/checkout with showCart(). Lambda ActionListener.
        cartButton.addActionListener(e -> showCart());
        // Put the Cart button into the top bar.
        top.add(cartButton);

        // Make the My Account button, to see saved account details.
        JButton accountButton = new JButton("My Account");
        // Event handling: when My Account is clicked, run showAccount(). Lambda ActionListener.
        accountButton.addActionListener(e -> showAccount());
        // Put the My Account button into the top bar.
        top.add(accountButton);

        // Make the My Orders button, to see past orders.
        JButton ordersButton = new JButton("My Orders");
        // Event handling: when My Orders is clicked, run showOrders(). Lambda ActionListener.
        ordersButton.addActionListener(e -> showOrders());
        // Put the My Orders button into the top bar.
        top.add(ordersButton);

        // Only Admin or Seller can add products. instanceof checks the real type of currentUser at runtime.
        if (currentUser instanceof Admin || currentUser instanceof Seller) {
            // Make the Add Product button, only for Admin/Seller. Customers never see it.
            JButton addButton = new JButton("Add Product");
            // Event handling: when Add Product is clicked, run showAddProduct(). Lambda ActionListener.
            addButton.addActionListener(e -> showAddProduct());
            // Put the Add Product button into the top bar.
            top.add(addButton);
        }

        // Make the Logout button, so the user can go back to the login screen.
        JButton logoutButton = new JButton("Logout");
        // Event handling: when Logout is clicked, run the three lines inside this lambda block.
        logoutButton.addActionListener(e -> {
            // Save everything to the database file before logging out, so cart/orders are not lost.
            store.save();
            // Create a new login window and show it. The same Store is passed, so saved accounts stay.
            new LoginFrame(store).setVisible(true);
            // Close this shop window, because the user logged out.
            dispose();
        });
        // Put the Logout button into the top bar.
        top.add(logoutButton);

        // Return the finished top bar panel to the constructor, which adds it to the window.
        return top;
    }

    // Center: category buttons on top, product list below
    // Method: build and return the centre panel: category buttons on top, product list in middle, message at bottom.
    private JPanel makeCenter() {
        // Make the centre panel with BorderLayout, so categories, products and message get separate areas.
        JPanel center = new JPanel(new BorderLayout(10, 10));

        // Make the categories panel. FlowLayout centred puts the category buttons in a row in the middle.
        JPanel categories = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        // Make an array of category names. A loop below makes one button for each name, so we do not repeat code.
        String[] names = {"Electronics", "Fashion", "Grocery", "Sports"};
        // For-each loop: take each category name one by one from the array.
        for (String name : names) {
            // Make a button with this category name, for example "Sports".
            JButton button = new JButton(name);
            // Make the category button text Arial, bold, size 15, easy to see and click.
            button.setFont(new Font("Arial", Font.BOLD, 15));
            // When a category is clicked, show only that category
            // Event handling: on click, ask Store for only this category's products and show them. Lambda ActionListener; it remembers this loop's name.
            button.addActionListener(e -> showProducts(store.filterByCategory(name)));
            // Put this category button into the categories panel.
            categories.add(button);
        }
        // Put the categories panel at the top (NORTH) of the centre area.
        center.add(categories, BorderLayout.NORTH);

        // Set productPanel layout to BoxLayout vertical (Y_AXIS), so product rows stack one below another.
        productPanel.setLayout(new BoxLayout(productPanel, BoxLayout.Y_AXIS));
        // Put productPanel inside a JScrollPane (scroll bar) in the CENTER, so many products can be scrolled.
        center.add(new JScrollPane(productPanel), BorderLayout.CENTER);

        // Set the message label font: Arial, normal, size 16.
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        // Put the message label at the bottom (SOUTH) of the centre area.
        center.add(messageLabel, BorderLayout.SOUTH);

        // Return the finished centre panel to the constructor, which adds it to the window.
        return center;
    }

    // Search by product name OR category. Example: "sports" shows sports items.
    // Method: read the typed keyword and show matching products. Called by Search button and by Enter key.
    private void search() {
        // Get the typed text from the search box. trim() removes extra spaces from start and end.
        String keyword = searchField.getText().trim();
        // Check if the user typed nothing. isEmpty() is true when the text has no characters.
        if (keyword.isEmpty()) {
            // Show a popup telling the user to type something first, with examples.
            JOptionPane.showMessageDialog(this,
                    "Type something first. Example: sports, football, mobile, shirt");
            // Stop the method here. return exits early, so no empty search runs.
            return;
        }
        // Ask the Store to search products by name or category, then show only the matching products.
        showProducts(store.searchProducts(keyword));
    }

    // Show the given products, one row per product,
    // each row with Add to Cart and Buy Now buttons.
    // Method: display a list of products on screen. Used by both search and category buttons (code reuse).
    private void showProducts(List<Product> products) {
        // Remove all old product rows first, so new results replace old results and do not pile up.
        productPanel.removeAll(); // clear old products

        // Check if no product matched the search or category.
        if (products.isEmpty()) {
            // Show a helpful message with example keywords the user can try.
            messageLabel.setText("No product found. Try: sports, football, mobile, shirt, shoes");
        // Else branch: runs when at least one product was found.
        } else {
            // Show how many products were found. size() gives the number of items in the list.
            messageLabel.setText(products.size() + " product(s) found.");
            // For-each loop: take each product from the list one by one.
            for (Product product : products) {
                // Make one row panel for this product (with its buttons) and add it to productPanel.
                productPanel.add(makeProductRow(product));
            }
        }

        // Tell Swing the panel changed, so it recalculates layout. Needed after adding/removing rows at runtime.
        productPanel.revalidate(); // refresh the panel
        // Redraw the panel on screen, so the user actually sees the new products.
        productPanel.repaint();
    }

    // One product row: name + price on the left, buttons on the right
    // Method: build and return one product row panel: product info in centre, Add to Cart and Buy Now on the right.
    private JPanel makeProductRow(Product product) {
        // Make the row panel with BorderLayout: info in CENTER, buttons in EAST (right).
        JPanel row = new JPanel(new BorderLayout(10, 5));
        // Give the row a border: a light grey line outside plus empty padding inside, so rows look like separate cards.
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY),
                BorderFactory.createEmptyBorder(10, 15, 10, 15)));
        // Limit the row size to 850 wide and 90 tall, so BoxLayout does not stretch it too big.
        row.setMaximumSize(new Dimension(850, 90));

        // Build HTML text for the label: bold name, category, final price after discount, percent OFF, and stock. HTML allows bold and colours in a JLabel.
        String text = "<html><b>" + product.getName() + "</b> (" + product.getCategory() + ")<br>"
                + Product.CURRENCY + String.format("%.0f", product.getFinalPrice())
                + "  <font color='orange'>" + (int) product.getDiscountPercent() + "% OFF</font>"
                + "   Stock: " + product.getStock() + "</html>";
        // Make a label showing that HTML product text.
        JLabel label = new JLabel(text);
        // Set the product label font: Arial, normal, size 15.
        label.setFont(new Font("Arial", Font.PLAIN, 15));
        // Put the product info label in the CENTER of the row.
        row.add(label, BorderLayout.CENTER);

        // Make a small buttons panel. FlowLayout right-aligned puts the two buttons on the right side.
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));

        // Make the Add to Cart button for this product.
        JButton addToCart = new JButton("Add to Cart");
        // Paint Add to Cart orange, like Daraz, so it stands out.
        addToCart.setBackground(DARAZ_ORANGE);
        // Make its text white, so it is clear on orange.
        addToCart.setForeground(Color.WHITE);
        // Event handling: on click, add THIS product to cart and stay on page (false = not Buy Now). Lambda remembers this product.
        addToCart.addActionListener(e -> addToCart(product, false));
        // Put the Add to Cart button into the buttons panel.
        buttons.add(addToCart);

        // Make the Buy Now button for this product.
        JButton buyNow = new JButton("Buy Now");
        // Event handling: on click, add THIS product to cart and open cart directly (true = Buy Now). Lambda ActionListener.
        buyNow.addActionListener(e -> addToCart(product, true));
        // Put the Buy Now button into the buttons panel.
        buttons.add(buyNow);

        // Put the buttons panel on the right (EAST) side of the row.
        row.add(buttons, BorderLayout.EAST);
        // Return the finished row, so showProducts() can add it to productPanel.
        return row;
    }

    // Add one product to the cart. If buyNow is true, open the cart directly.
    // Method: add one product to the customer's cart, save it, and either show a message or open checkout.
    private void addToCart(Product product, boolean buyNow) {
        // Get the logged-in user as a Customer. Only customers have a cart; getCustomer() shows a message for others.
        Customer customer = getCustomer();
        // If there is no customer (Admin/Seller, or error), stop here and add nothing.
        if (customer == null) return;
        // Try block: adding can fail if stock is finished, so we try it and catch the error below.
        try {
            // Add one quantity of this product to the customer's cart. This also reduces/checks stock in the cart logic.
            customer.getCart().addItem(product);
            // Save the whole store to the database file, so the cart stays saved after closing the program.
            store.save(); // save cart in database
            // Update the Cart button text with the new total quantity.
            updateCartButton();
            // Check if the user clicked Buy Now (true) instead of Add to Cart (false).
            if (buyNow) {
                // Buy Now: open the cart/checkout window directly, so the user can pay at once.
                showCart();
            // Else branch: normal Add to Cart, user stays on the product page.
            } else {
                // Show a small popup confirming the product was added to the cart.
                JOptionPane.showMessageDialog(this, product.getName() + " added to cart.");
            }
        // Catch block: runs if the product is out of stock and OutOfStockException is thrown, so the program does not crash.
        } catch (OutOfStockException e) {
            // Show a warning popup with the out-of-stock reason.
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Out of Stock", JOptionPane.WARNING_MESSAGE);
        }
    }

    // Only a Customer has a cart
    // Method: return currentUser as Customer if he really is one, otherwise show a message and return null.
    private Customer getCustomer() {
        // instanceof checks the real type. If it is Customer, cast (convert) Person to Customer and return it, so we can use getCart().
        if (currentUser instanceof Customer) return (Customer) currentUser;
        // Not a customer: show a popup explaining only a Customer account can buy.
        JOptionPane.showMessageDialog(this,
                "Only a Customer account can buy. Logout and login as Customer.");
        // Return null to tell the caller "no customer", so the caller stops safely.
        return null;
    }

    // Method: refresh the Cart button text, for example "Cart (3)", after cart changes.
    private void updateCartButton() {
        // Only customers have a cart, so only update the button for a Customer. instanceof checks the real type.
        if (currentUser instanceof Customer) {
            // Cast to Customer, get the cart, and get total quantity of all items in it.
            int count = ((Customer) currentUser).getCart().getTotalQuantity();
            // Set the Cart button text with the new count.
            cartButton.setText("Cart (" + count + ")");
        }
    }

    // Cart window: see items, choose payment, place order
    // Method: show the cart, let the user remove/clear items or choose payment and place the order (checkout).
    private void showCart() {
        // Get the logged-in user as Customer. Only customers have a cart.
        Customer customer = getCustomer();
        // If no customer, stop here. getCustomer() already showed the message.
        if (customer == null) return;
        // Get this customer's cart object, so we can read its items and total.
        Cart cart = customer.getCart();
        // Check if the cart has no items.
        if (cart.isEmpty()) {
            // Tell the user the cart is empty. There is nothing to checkout.
            JOptionPane.showMessageDialog(this, "Your cart is empty.");
            // Stop the method here.
            return;
        }

        // Start building the cart text for the popup, with a heading and blank line. \n means new line.
        String text = "Your Cart:\n\n";
        // For-each loop: take each cart item (product + quantity) one by one.
        for (CartItem item : cart.getItems()) {
            // Add one line: product name, quantity, and subtotal (price x quantity) for this item.
            text += item.getProduct().getName() + " x" + item.getQuantity()
                    + " = " + Product.CURRENCY
                    + String.format("%.0f", item.getSubtotal()) + "\n";
        }
        // Add delivery (free) and the grand total of the whole cart at the end of the text.
        text += "\nDelivery: FREE\nTOTAL: " + Product.CURRENCY
                + String.format("%.0f", cart.getTotal());

        // Make the list of button options for the checkout popup: three payments, remove, clear, cancel. Their index numbers are 0 to 5.
        String[] options = {"Cash on Delivery", "Card", "JazzCash",
                "Remove Item", "Clear Cart", "Cancel"};
        // Show the checkout popup with cart text and those option buttons. choice saves the index of the clicked button, or -1 if closed.
        int choice = JOptionPane.showOptionDialog(this, text, "Checkout",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        // If user clicked Cancel (index 5) or closed the popup (-1), stop and do nothing.
        if (choice == 5 || choice == -1) return; // Cancel

        // If user clicked Clear Cart (index 4), remove everything from the cart.
        if (choice == 4) { // Clear Cart
            // Remove all items from the cart.
            cart.clear();
            // Save the empty cart to the database file.
            store.save();
            // Update Cart button text back to "Cart (0)".
            updateCartButton();
            // Tell the user the cart was cleared.
            JOptionPane.showMessageDialog(this, "Cart cleared.");
            // Stop here. No order is placed.
            return;
        }

        // If user clicked Remove Item (index 3), let him choose one item to remove.
        if (choice == 3) { // Remove Item
            // Open the remove-item chooser for this customer.
            removeCartItem(customer);
            // Stop here. No order is placed yet.
            return;
        }

        // Payment: polymorphism - one Payable type, three behaviours
        // Declare a payment variable of interface type Payable. The real object below decides how payment works (polymorphism).
        Payable payment;
        // Choice 0 means Cash on Delivery, so create that payment object.
        if (choice == 0) payment = new CashOnDelivery();
        // Choice 1 means Card, so create a card payment object (demo card ending 4242).
        else if (choice == 1) payment = new CardPayment("4242");
        // Otherwise choice is 2, JazzCash, so create JazzCash payment with the customer's phone number.
        else payment = new JazzCashPayment(customer.getPhone());

        // Try block: checkout can fail (empty cart or out of stock), so we try it and catch errors below.
        try {
            // Ask Store to place the order: it uses the chosen payment, saves the order, and clears the cart.
            Order order = store.checkout(customer, payment);
            // Update Cart button text, now back to "Cart (0)" after checkout.
            updateCartButton();
            // Make a text area showing the order receipt (order details and payment message).
            JTextArea receipt = new JTextArea(order.getReceipt());
            // Make the receipt read-only, so the user cannot edit it. He can only read/copy it.
            receipt.setEditable(false);
            // Show the receipt in a popup with a scroll bar, titled "Order Placed Successfully!".
            JOptionPane.showMessageDialog(this, new JScrollPane(receipt),
                    "Order Placed Successfully!", JOptionPane.INFORMATION_MESSAGE);
            // Hide products again, like a fresh home screen
            // Remove all product rows, so the home screen looks fresh after ordering.
            productPanel.removeAll();
            // Tell Swing the panel changed, so layout is recalculated.
            productPanel.revalidate();
            // Redraw the panel, so the user sees the empty product area.
            productPanel.repaint();
            // Show a thank-you message and guide the user to search again.
            messageLabel.setText("Thank you! Search again or choose a category.");
        // Catch block: runs if checkout fails. The | means catch EmptyCartException OR OutOfStockException here.
        } catch (EmptyCartException | OutOfStockException e) {
            // Show an error popup with the reason, so the user knows what went wrong.
            JOptionPane.showMessageDialog(this, e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method: let the customer pick one cart item from a dropdown and remove only that item.
    private void removeCartItem(Customer customer) {
        // Get the list of items currently in this customer's cart.
        List<CartItem> items = customer.getCart().getItems();
        // Make a String array with the same size as the items list, to hold product names for the dropdown.
        String[] names = new String[items.size()];
        // For loop with index i: go through every item position, from 0 to size-1.
        for (int i = 0; i < items.size(); i++) {
            // Put this item's product name into the names array at the same position.
            names[i] = items.get(i).getProduct().getName();
        }
        // Show a popup with a dropdown of product names. picked saves the chosen name, or null if cancelled.
        Object picked = JOptionPane.showInputDialog(this, "Select item to remove:",
                "Remove Item", JOptionPane.PLAIN_MESSAGE, null, names, names[0]);
        // If user cancelled (picked is null), stop and remove nothing.
        if (picked == null) return;
        // For-each loop: check each cart item to find the one with the picked name.
        for (CartItem item : items) {
            // Compare this item's product name with the picked name. equals() compares text correctly.
            if (item.getProduct().getName().equals(picked)) {
                // Found it: remove this product from the cart using its product id.
                customer.getCart().removeItem(item.getProduct().getId());
                // Stop the loop. We removed the item, no need to check more.
                break;
            }
        }
        // Save the changed cart to the database file.
        store.save();
        // Update the Cart button count after removal.
        updateCartButton();
        // Tell the user which item was removed.
        JOptionPane.showMessageDialog(this, picked + " removed from cart.");
    }

    // Method: show orders. Customers see only their own orders; Admin/Seller see all orders.
    private void showOrders() {
        // Declare the orders list. It will be filled in one of the two branches below.
        List<Order> orders;
        // Check if the logged-in user is a Customer. instanceof checks the real type.
        if (currentUser instanceof Customer) {
            // Customer: get only this customer's orders from the Store. Cast Person to Customer first.
            orders = store.getOrdersFor((Customer) currentUser);
        // Else branch: Admin or Seller.
        } else {
            // Admin/Seller: get all orders in the system from the Store.
            orders = store.getAllOrders();
        }
        // Check if there are no orders to show.
        if (orders.isEmpty()) {
            // Tell the user there are no orders yet.
            JOptionPane.showMessageDialog(this, "No orders yet.");
            // Stop the method here.
            return;
        }
        // Start with empty text. We will add one line per order below.
        String text = "";
        // For-each loop: take each order one by one and add its text plus a new line. Order's toString() gives its summary.
        for (Order order : orders) text += order + "\n";
        // Show all orders together in a popup titled "My Orders".
        JOptionPane.showMessageDialog(this, text, "My Orders",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Method: show the customer's saved account details from the database: name, email, phone, address, cart and orders count.
    private void showAccount() {
        // Get the logged-in user as Customer. Account details like address/phone belong to Customer.
        Customer customer = getCustomer();
        // If no customer, stop here. getCustomer() already showed the message.
        if (customer == null) return;
        // Build the account text line by line: heading, name, email, phone, address, cart items count, and orders placed count.
        String text = "MY ACCOUNT (saved in database)\n\n"
                + "Name: " + customer.getName() + "\n"
                + "Email: " + customer.getEmail() + "\n"
                + "Phone: " + customer.getPhone() + "\n"
                + "Address: " + customer.getAddress() + "\n\n"
                + "Cart items: " + customer.getCart().getTotalQuantity() + "\n"
                + "Orders placed: " + store.getOrdersFor(customer).size();
        // Show the account details in a popup titled "My Account".
        JOptionPane.showMessageDialog(this, text, "My Account",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Admin / Seller only: add a new product
    // Method: show the add-product form. Only Admin/Seller see the button that opens this.
    private void showAddProduct() {
        // Make a text box for the new product name.
        JTextField name = new JTextField();
        // Make a text box for the price. The user types it as text, we convert it to a number later.
        JTextField price = new JTextField();
        // Make a text box for the stock quantity. Also converted to a number later.
        JTextField stock = new JTextField();
        // Make a dropdown (JComboBox) to choose the category, so spelling always matches existing categories.
        JComboBox<String> category = new JComboBox<>(
                new String[]{"Electronics", "Fashion", "Grocery", "Sports"});
        // Make an array of labels and input boxes in order, for the popup form.
        Object[] fields = {"Product name:", name, "Price (Rs.):", price,
                "Stock:", stock, "Category:", category};

        // Show the Add Product popup with OK and Cancel buttons. result saves which button was clicked.
        int result = JOptionPane.showConfirmDialog(this, fields, "Add Product",
                JOptionPane.OK_CANCEL_OPTION);
        // If user did not click OK, stop and add nothing.
        if (result != JOptionPane.OK_OPTION) return;

        // Try block: converting price/stock text to numbers can fail if user types letters, so we catch that below.
        try {
            // Ask Store to create and save the product. parseDouble converts price text to decimal, parseInt converts stock text to whole number.
            Product product = store.createProduct((String) category.getSelectedItem(),
                    name.getText(), Double.parseDouble(price.getText()),
                    Integer.parseInt(stock.getText()));
            // Show success popup with the new product name, and tell the user to search for it to see it.
            JOptionPane.showMessageDialog(this, "Product added: " + product.getName()
                    + "\nSearch for it to see it.");
        // Catch block: runs if price or stock is not a number and NumberFormatException is thrown.
        } catch (NumberFormatException e) {
            // Show an error popup telling the user price and stock must be numbers.
            JOptionPane.showMessageDialog(this, "Price and stock must be numbers.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
