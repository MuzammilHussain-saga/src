// Package and imports: this file is in the gui package (all windows/screens live here).
// We import the shopping package for Store, Person and exceptions, Swing (javax.swing) for GUI windows/buttons, and AWT (java.awt) for layout, colour and font.
package gui;

import shopping.*;

import javax.swing.*;
import java.awt.*;

// GUI PACKAGE: all windows/screens live in the gui package.
// This is the FIRST screen when the program runs:
// the user chooses Login or Create Account, like a typical system.
// There are NO demo accounts - every user creates and saves his own account.
// Class: LoginFrame is the login window. It extends JFrame, so it IS a Swing window (inheritance).
public class LoginFrame extends JFrame {
    // Field: the Store object holds all users, products and orders. final means it is set once and never changed.
    private final Store store;
    // Field: a constant Daraz orange colour. static means it belongs to the class, not to each object. final means it cannot change.
    private static final Color DARAZ_ORANGE = new Color(0xF5, 0x72, 0x24);

    // Constructor: runs when a LoginFrame object is created. It receives the Store and builds the whole window.
    public LoginFrame(Store store) {
        // Call the parent JFrame constructor with the window title shown at the top.
        super("Daraz - Welcome");
        // Save the given Store into this object's field, so other methods can use it. this means "this object".
        this.store = store;
        // Close the whole program when this window is closed (the X button).
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Set the window size: 450 pixels wide and 420 pixels tall.
        setSize(450, 420);
        // Put the window in the centre of the screen. null means centre, not next to another window.
        setLocationRelativeTo(null);
        // Use BorderLayout: it divides the window into NORTH (top), CENTER, SOUTH, EAST and WEST areas, with 10 pixel gaps.
        setLayout(new BorderLayout(10, 10));

        // Make the top header panel. JPanel is a box that holds other GUI parts. FlowLayout puts parts in a row, centred.
        JPanel header = new JPanel(new FlowLayout(FlowLayout.CENTER));
        // Paint the header background Daraz orange, like the real Daraz app.
        header.setBackground(DARAZ_ORANGE);
        // Make a JLabel, which is simple text on screen, showing the word "daraz" as the logo.
        JLabel logo = new JLabel("daraz");
        // Make the logo text big and bold: Arial font, bold style, size 40.
        logo.setFont(new Font("Arial", Font.BOLD, 40));
        // Make the logo text white, so it is clear on the orange background.
        logo.setForeground(Color.WHITE);
        // Put the logo label inside the header panel.
        header.add(logo);
        // Put the header panel at the top (NORTH) of the window.
        add(header, BorderLayout.NORTH);

        // Make the centre panel with GridLayout: 4 rows, 1 column, so welcome text and buttons stack vertically.
        JPanel center = new JPanel(new GridLayout(4, 1, 10, 15));
        // Add empty space (padding) around the centre panel: top 30, left 60, bottom 30, right 60 pixels.
        center.setBorder(BorderFactory.createEmptyBorder(30, 60, 30, 60));
        // Make a centred welcome label telling the user to login or create an account.
        JLabel welcome = new JLabel("Welcome! Please login or create an account.",
                SwingConstants.CENTER);
        // Set the welcome text font: Arial, normal (not bold), size 15.
        welcome.setFont(new Font("Arial", Font.PLAIN, 15));
        // Put the welcome label in the centre panel (first row).
        center.add(welcome);

        // Make the Login button. JButton is a clickable Swing button.
        JButton loginBtn = new JButton("Login");
        // Paint the Login button background orange, so it stands out as the main button.
        loginBtn.setBackground(DARAZ_ORANGE);
        // Make the Login button text white, so it is clear on orange.
        loginBtn.setForeground(Color.WHITE);
        // Make the Login button text Arial, bold, size 16, so it is easy to read.
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        // Put the Login button in the centre panel (second row).
        center.add(loginBtn);

        // Make the Create New Account button for new users who have no account yet.
        JButton registerBtn = new JButton("Create New Account");
        // Make this button text Arial, bold, size 16, same size as the Login button.
        registerBtn.setFont(new Font("Arial", Font.BOLD, 16));
        // Put the Create New Account button in the centre panel (third row).
        center.add(registerBtn);

        // Make a centred note label telling the user the account is saved in the database.
        JLabel note = new JLabel("Your account is saved in the database.",
                SwingConstants.CENTER);
        // Put the note label in the centre panel (fourth row).
        center.add(note);
        // Put the whole centre panel in the CENTER area of the window.
        add(center, BorderLayout.CENTER);

        // Event handling: when Login is clicked, run showLoginForm(). This is an ActionListener written as a lambda (e -> ...), a short way to say "when clicked, do this".
        loginBtn.addActionListener(e -> showLoginForm());
        // Event handling: when Create New Account is clicked, run showRegisterForm(). Again a lambda ActionListener.
        registerBtn.addActionListener(e -> showRegisterForm());
    }

    // Method: open the main shop window for the logged-in user, then close this login window.
    // Person is the parent type, so Customer, Seller or Admin can all be passed here (polymorphism).
    private void openShop(Person user) {
        // Create the main shop window (MainFrame), giving it the Store and the logged-in user.
        MainFrame shop = new MainFrame(store, user);
        // Show the shop window on screen. A JFrame is hidden until setVisible(true) is called.
        shop.setVisible(true);
        // Close and remove this login window, because the user is now inside the shop.
        dispose(); // close the login window
    }

    // Method: show the login form (email and password) in a small popup dialog.
    private void showLoginForm() {
        // Make a text box where the user types the email. JTextField is a one-line input box.
        JTextField email = new JTextField();
        // Make a password box. JPasswordField hides the typed characters with dots for safety.
        JPasswordField password = new JPasswordField();
        // Make an array that mixes labels and input boxes in order, so the dialog shows "Email:", box, "Password:", box.
        Object[] fields = {"Email:", email, "Password:", password};
        // Show the popup dialog with OK and Cancel buttons, and save which button the user clicked in result.
        int result = JOptionPane.showConfirmDialog(this, fields, "Login",
                JOptionPane.OK_CANCEL_OPTION);
        // If the user did not click OK (clicked Cancel or closed it), stop here and do nothing.
        if (result != JOptionPane.OK_OPTION) return;
        // Try block: try to login. If login fails, an exception is thrown and the catch block below runs.
        try {
            // Ask the Store to check email and password. trim() removes extra spaces. getPassword() gives char[], so new String(...) makes it text.
            Person user = store.login(email.getText().trim(),
                    new String(password.getPassword()));
            // Login worked: show a welcome message with the user's name and role (Customer/Seller/Admin).
            JOptionPane.showMessageDialog(this,
                    "Welcome back, " + user.getName() + " (" + user.getRole() + ")!");
            // Open the main shop window for this user and close the login window.
            openShop(user);
        // Catch block: runs only if login fails and InvalidLoginException is thrown, so the program does not crash.
        } catch (InvalidLoginException ex) {
            // Show an error popup with the reason, and tell new users to create an account.
            JOptionPane.showMessageDialog(this, ex.getMessage()
                    + "\nIf you are new, click Create New Account.",
                    "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Method: show the create-account form, so a new user can register and save an account in the database.
    private void showRegisterForm() {
        // Make a dropdown list (JComboBox) so the user chooses the account type: Customer, Seller or Admin.
        JComboBox<String> role = new JComboBox<>(new String[]{"Customer", "Seller", "Admin"});
        // Make a text box for the full name.
        JTextField name = new JTextField();
        // Make a text box for the email. This email will be used for login later.
        JTextField email = new JTextField();
        // Make a password box that hides typed characters.
        JPasswordField password = new JPasswordField();
        // Make a text box for the home address (mainly needed for customers, for delivery).
        JTextField address = new JTextField();
        // Make a text box for the phone number (mainly needed for customers).
        JTextField phone = new JTextField();
        // Make an array of labels and input boxes in order, so the dialog shows each question with its box.
        Object[] fields = {
                "Account type:", role,
                "Full name:", name,
                "Email:", email,
                "Password:", password,
                "Address (customers):", address,
                "Phone (customers):", phone
        };
        // Show the create-account popup with OK and Cancel buttons, and save the clicked button in result.
        int result = JOptionPane.showConfirmDialog(this, fields, "Create New Account",
                JOptionPane.OK_CANCEL_OPTION);
        // If the user did not click OK, stop here and create nothing.
        if (result != JOptionPane.OK_OPTION) return;
        // Try block: try to create the account. If something is wrong, the catch block shows the error.
        try {
            // Ask the Store to register the user with all typed values. (String) casts the dropdown choice to text. The Store saves it in the database.
            Person user = store.register((String) role.getSelectedItem(),
                    name.getText(), email.getText().trim(),
                    new String(password.getPassword()),
                    address.getText(), phone.getText());
            // Account created: show a success message with the user's name and role, and explain next time they just login.
            JOptionPane.showMessageDialog(this,
                    "Account created and saved in the database!\n"
                    + "Welcome, " + user.getName() + " (" + user.getRole() + ").\n"
                    + "Next time, just login with your email and password.");
            // Open the main shop window for the new user and close the login window.
            openShop(user);
        // Catch block: runs if registration fails, for example the email is already used or a field is empty.
        } catch (InvalidLoginException ex) {
            // Show an error popup explaining why the account could not be created.
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Cannot Create Account", JOptionPane.ERROR_MESSAGE);
        }
    }
}
