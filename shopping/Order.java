// This package groups all shopping classes together, so they can easily use each other.
package shopping;

// Import block: Serializable for saving orders to file, LocalDateTime/DateTimeFormatter for order date and time, java.util for collections like List/ArrayList.
import java.io.Serializable;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.time.format.DateTimeFormatter;
import java.util.*;


// This class represents one completed order. It implements Serializable so orders can be saved in the database and loaded again later.
public class Order implements Serializable {
    // serialVersionUID is a version number for saving/loading objects (serialization); static = belongs to class, final = never changes.
    private static final long serialVersionUID = 1L;
    // static counter shared by ALL orders: it remembers the next order number, so every order gets a different id starting from 1001.
    private static int nextOrderId = 1001;
    // Encapsulation: private final order id; final means once given in the constructor, it can never change.
    private final int orderId;
    // Composition: an Order HAS-A Customer who placed it. private keeps it hidden, final means it cannot be replaced later.
    private final Customer customer;
    // Collections + composition: a List holding all CartItem lines that were bought in this order.
    private final List<CartItem> items;
    // The final total amount paid for this order; final so the bill cannot change after ordering.
    private final double total;
    // Text describing how payment was done, for example cash or card with its message.
    private final String paymentMethod;
    // Date and time when this order was placed, so the receipt can show it.
    private final LocalDateTime dateTime;
    // Enum type OrderStatus (for example PLACED): using an enum keeps status to only fixed, valid values instead of any random text. Not final because status can change later.
    private OrderStatus status;

    // Constructor: runs when checkout creates a new Order, and it fills all fields with the given values.
    public Order(Customer customer, List<CartItem> items, double total, String paymentMethod) {
        // Give this order the current next id, then increase the shared counter by 1 for the next order (nextOrderId++ means use, then add 1).
        this.orderId = nextOrderId++;
        // Store which customer placed this order.
        this.customer = customer;
        // Copy the cart items into a NEW ArrayList, so later clearing/changing the cart does not change this saved order.
        this.items = new ArrayList<>(items);
        // Store the total amount of this order.
        this.total = total;
        // Store the payment method text for the receipt.
        this.paymentMethod = paymentMethod;
        // Save the current date and time as the order time.
        this.dateTime = LocalDateTime.now();
        // Set the starting status using the enum value PLACED, meaning the order has just been placed.
        this.status = OrderStatus.PLACED;
    }

    // Getter (encapsulation): give the order id to other classes without letting them change it.
    public int getOrderId() { return orderId; }
    // Getter (encapsulation): give the customer who placed this order.
    public Customer getCustomer() { return customer; }
    // Getter (encapsulation): give the list of bought items.
    public List<CartItem> getItems() { return items; }
    // Getter (encapsulation): give the total amount of this order.
    public double getTotal() { return total; }
    // Getter (encapsulation): give the current enum status of this order.
    public OrderStatus getStatus() { return status; }
    // Setter (encapsulation): controlled way to change status later, for example from PLACED to a later stage.
    public void setStatus(OrderStatus status) { this.status = status; }

    // Build a full text receipt for this order; Store saves this text in orders.txt and the GUI can show it.
    public String getReceipt() {
        // StringBuilder is used to join many pieces of text step by step; it is faster and cleaner than adding strings again and again.
        StringBuilder sb = new StringBuilder();
        // Add the receipt heading with the order number; \n means move to a new line.
        sb.append("===== ORDER #").append(orderId).append(" =====\n");
        // Add the customer's name line.
        sb.append("Customer: ").append(customer.getName()).append("\n");
        // Add the customer's delivery address line.
        sb.append("Address: ").append(customer.getAddress()).append("\n");
        // Add the order date/time in day-month-year hour:minute format, which is easy for people to read.
        sb.append("Date: ").append(dateTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))).append("\n");
        // Add a separator line to make the receipt neat.
        sb.append("--------------------------\n");
        // For-each loop: go through every bought item one by one to print its line on the receipt.
        for (CartItem item : items) {
            // Add one item line: product name, quantity, currency and subtotal (formatted with no decimal places), then a new line.
            sb.append(item.getProduct().getName())
              .append(" x").append(item.getQuantity())
              .append(" = ").append(Product.CURRENCY)
              .append(String.format("%.0f", item.getSubtotal())).append("\n");
        }
        // Add a separator line after the item list.
        sb.append("--------------------------\n");
        // Add the delivery line; delivery is free in this project.
        sb.append("Delivery: FREE\n");
        // Add the grand total line with currency and total formatted with no decimal places.
        sb.append("TOTAL: ").append(Product.CURRENCY).append(String.format("%.0f", total)).append("\n");
        // Add the payment method line.
        sb.append("Payment: ").append(paymentMethod).append("\n");
        // Add the current order status (enum value) line.
        sb.append("Status: ").append(status).append("\n");
        // Convert the StringBuilder into a normal String and give the complete receipt back to the caller.
        return sb.toString();
    }

    // @Override means we are replacing Object's toString method, so printing an Order shows a short, useful summary instead of a memory address.
    @Override public String toString() {
        // Return one short line: order number, customer name, total with currency, and status; useful in lists in the GUI.
        return "Order #" + orderId + " - " + customer.getName() + " - "
                + Product.CURRENCY + String.format("%.0f", total) + " - " + status;
    }
}
