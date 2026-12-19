// Package and imports: this file is in the database package (saving/loading data lives here).
// We import Store from the shopping package, and java.io for file reading/writing (File, streams, IOException).
package database;

import shopping.Store;
import java.io.*;

// DATABASE (simple file database using Java Serialization)
// Concept: Serialization = saving a whole Java object into a file.
// Deserialization = loading that object back when the program starts again.
// Real apps like Daraz use a real database (MySQL/PostgreSQL) on a server.
// For a student project, a file database is perfect: no installation needed,
// and your account, cart, orders and product stock stay saved after closing.
// Class: Database only has static save/load methods, so we call Database.save(...) directly without making an object.
public class Database {
    // Field: the path of the database file. static = belongs to the class. final = constant, never changes. Data is saved in data/store.dat.
    private static final String FILE_NAME = "data/store.dat";

    // Save the whole store (users + products + orders + carts inside customers)
    // Method: save the whole Store object into the file using serialization, so data stays after the program closes.
    public static void save(Store store) {
        // Try block: file work can fail (for example no permission), so we try it and catch the error below instead of crashing.
        try {
            // Make a File object that points to data/store.dat. It is just a path, the file may not exist yet.
            File file = new File(FILE_NAME);
            // If there is a parent folder (data), create it if it does not exist yet. mkdirs() makes the folder(s).
            if (file.getParentFile() != null) file.getParentFile().mkdirs();
            // Open an ObjectOutputStream to write objects into the file. Try-with-resources closes the stream automatically when done.
            try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(file))) {
                // Serialization: write the whole Store object (with users, products, orders and carts inside) into the file in one line.
                out.writeObject(store);
            }
        // Catch block: runs only if saving fails with an IOException, so the program keeps running.
        } catch (IOException e) {
            // Print the error reason on the console, so the developer knows saving failed and why.
            System.out.println("Database save failed: " + e.getMessage());
        }
    }

    // Load saved store. Returns null if this is the first run (no file yet).
    // Method: load the saved Store object back from the file using deserialization, when the program starts.
    public static Store load() {
        // Make a File object that points to data/store.dat, to check and read it.
        File file = new File(FILE_NAME);
        // If the file does not exist, this is the first run, so return null. The caller then creates a fresh Store.
        if (!file.exists()) return null;
        // Open an ObjectInputStream to read objects from the file. Try-with-resources closes it automatically. If reading fails, catch runs.
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            // Deserialization: read the saved object back and cast it to Store, because readObject() returns a general Object.
            return (Store) in.readObject();
        // Catch block: runs if the file is damaged (IOException) or the class changed (ClassNotFoundException). The | means catch either error here.
        } catch (IOException | ClassNotFoundException e) {
            // Print the error reason, so we know loading failed and the program will start fresh.
            System.out.println("Database load failed, starting fresh: " + e.getMessage());
            // Return null, so the caller creates a new fresh Store instead of crashing.
            return null;
        }
    }
}
