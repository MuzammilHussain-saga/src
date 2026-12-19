// This package groups all shopping classes together, so they can easily use each other.
package shopping;

// Import block: LoginFrame is our first GUI screen, and SwingUtilities is Java's tool for safely starting a Swing GUI.
import gui.LoginFrame;
import javax.swing.SwingUtilities;

// Starting point of the program
// This class only starts the app; all real work is done by Store and the GUI classes.
public class Main {
    // main method: Java always starts running the program from here. static means Java can call it without creating a Main object first.
    public static void main(String[] args) {
        // Run the GUI code on Swing's special GUI thread, so the window opens safely and does not freeze or behave strangely.
        SwingUtilities.invokeLater(() -> {
            // Load saved data from the database file if it exists, otherwise create a fresh store with demo products (file handling / persistence).
            Store store = Store.loadOrCreate(); // DATABASE: restore saved accounts/carts/orders
            // Create the first screen (Login or Create Account) and give it the store, so it can check accounts and products.
            LoginFrame frame = new LoginFrame(store); // first screen: Login or Create Account
            // Make the login window visible on the screen for the user.
            frame.setVisible(true);
        });
    }
}
