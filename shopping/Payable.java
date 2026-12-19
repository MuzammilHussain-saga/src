// This file is in the "shopping" package, so it is grouped with the other shopping classes.
package shopping;

// INTERFACE + POLYMORPHISM: Payable is an interface, which is like a promise or contract.
// Any payment class that implements Payable must provide the methods written below.
// This is polymorphism because one Payable type can hold many payment methods
// (cash, card, JazzCash), and the same method call works in a different way for each one.
// The interface only says WHAT must be done, not HOW it is done.
public interface Payable {
    // This method must be written by every payment class.
    // It takes the amount to pay and returns a message about the payment.
    // There is no body here because each payment class writes its own way to pay.
    String pay(double amount);
    // This method must also be written by every payment class.
    // It returns the name of the payment method, for example "JazzCash".
    // The program uses this name to show the chosen method to the user.
    String getMethodName();
}
