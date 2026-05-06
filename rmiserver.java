package mahadev; // Make sure this matches your folder name!

import java.rmi.*;
import java.rmi.registry.*;

public class rmiserver {
    public static void main(String[] args) {
        try {
            // Line 5: This is where your error likely is.
            // We create the implementation object.
            two twox = new two(); 
            
            // This starts the registry so you don't have to do it manually.
            LocateRegistry.createRegistry(1099); 
            
            Naming.rebind("palin", twox);
            System.out.println("Server is ready.");
        } catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}