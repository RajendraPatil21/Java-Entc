package mahadev;

import java.rmi.*;
import java.rmi.server.*;

public class two extends UnicastRemoteObject implements one {
    public two() throws RemoteException { 
        super(); 
    }

    public int palin(String a) throws RemoteException {
        System.out.println("Server received: " + a);
        
        String original = a;
        // Create a separate StringBuffer to reverse so we don't mutate the original
        String reversed = new StringBuilder(a).reverse().toString();
        
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reversed);
        
        if (original.equals(reversed)) {
            return 1;
        } else {
            return 0;
        }
    }
}