package mahadev; 

import java.sql.*; 

public class Database {  
    public static void main(String[] args) {  
        // 1. URL changed: Notice "/sonoo" is removed so we can connect to the server itself first
        String url = "jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        String user = "root";
        String pass = "root123"; 

        try {  
            Connection con = DriverManager.getConnection(url, user, pass);  
            Statement s = con.createStatement();  
            
            System.out.println("Setting up Database and Table...");
            
            // 2. Create the database and switch to it
            s.execute("CREATE DATABASE IF NOT EXISTS sonoo");
            s.execute("USE sonoo"); 
            
            // 3. Create the table
            s.execute("CREATE TABLE IF NOT EXISTS student (stud_id INT, stud_name VARCHAR(20), stud_address VARCHAR(30))");
            
            // 4. Insert Records
            System.out.println("Inserting data...");
            s.execute("insert into student values(001,'Arman','Delhi')"); 
            s.execute("insert into student values(002,'Robert','Canada')"); 
            s.execute("insert into student values(003,'Ahuja','Karnal')"); 
            
            // 5. Retrieve and Print Results
            System.out.println("Fetching records...");
            ResultSet rs = s.executeQuery("select * from student");  
            
            while (rs.next()) {  
                System.out.println("________________________________________");  
                System.out.println("Id of the student: " + rs.getInt(1));  
                System.out.println("Name of student: " + rs.getString(2));  
                System.out.println("Address of student: " + rs.getString(3));  
                System.out.println("________________________________________");  
            }  
            
            // 6. Cleanup
            s.close(); 
            con.close(); 
            System.out.println("Done!");

        } catch (SQLException err) {  
            System.out.println("SQL ERROR: " + err.getMessage());  
        } catch (Exception err) {  
            System.out.println("GENERAL ERROR: " + err);  
        }  
    }  
}