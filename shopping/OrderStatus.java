// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// These imports bring in ready-made Java classes.
// They are part of this file's import block, even though this small enum does not use them directly.
import java.io.Serializable;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.time.format.DateTimeFormatter;
import java.util.*;

// ENUM: an enum is a fixed set of constants, like a list of allowed choices.
// OrderStatus lists every state an order can be in, and no other value is allowed.
// This is safer than using plain text, because a spelling mistake cannot create a wrong status.
// The order of the values also shows the normal journey of an order:
// PLACED (order received), PACKED (ready in a box), SHIPPED (sent out),
// DELIVERED (reached the customer), and CANCELLED (order stopped).
public enum OrderStatus {
    // The order has been received but not packed yet.
    PLACED,
    // The order has been packed and is ready to send.
    PACKED,
    // The order has been sent out for delivery.
    SHIPPED,
    // The order has reached the customer. This is the final successful state.
    DELIVERED,
    // The order was cancelled and will not be delivered.
    CANCELLED
}
