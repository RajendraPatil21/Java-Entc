package mahadev;

import java.rmi.*;
import java.util.Scanner; // Import Scanner for user input

public class rmiclient {
    public static void main(String args[]) {
        // Create a Scanner object to read from the console
        Scanner input = new Scanner(System.in);
        
        try {
            // Look up the remote object
            one onex = (one) Naming.lookup("rmi://localhost/palin");
            
            System.out.print("Enter a string to check for palindrome: ");
            String testString = input.nextLine(); // Waits for your input
            
            // Call the remote method
            int result = onex.palin(testString);
            
            System.out.println("--- Results ---");
            if (result == 1) {
                System.out.println("'" + testString + "' is a Palindrome");
            } else {
                System.out.println("'" + testString + "' is NOT a Palindrome");
            }
            
        } catch (Exception e) {
            System.out.println("Client Exception: " + e);
        } finally {
            input.close(); // Clean up the scanner
        }
    }
}