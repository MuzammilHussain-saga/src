// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// CUSTOM EXCEPTION: this is our own exception type for one special problem.
// An exception is Java's way to report an error and stop the normal flow,
// so the program can catch it and show a friendly message instead of crashing.
// This one is thrown when a product has no stock left but someone tries to buy it.
// "extends Exception" means it inherits from Java's built-in Exception class (inheritance),
// so it works with try-catch blocks like any other exception.
public class OutOfStockException extends Exception {
    // This is the constructor. It runs when a new OutOfStockException is created.
    // It receives a message that explains the problem, for example which product is out of stock.
    public OutOfStockException(String message) {
        // Pass the message up to the parent Exception class.
        // The parent stores it, so later code can read it with getMessage().
        super(message);
    }
}
