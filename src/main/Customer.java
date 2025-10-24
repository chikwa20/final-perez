/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.config;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import static main.main.first;
import static main.main.viewDogs;



public class Customer {
    
    
public void transac() {
    Scanner sc = new Scanner(System.in);
    config db = new config();

    int uid = main.loggedInUserId; // current logged-in user id

    System.out.println("\n--- Your Adoption History / Receipt ---\n");

    // Build the SQL (no quotes around integer UID)
    String sql = "SELECT r.r_id, r.r_date, d.d_name, r.r_description " +
                 "FROM records_tbl r " +
                 "INNER JOIN dog_tbl d ON r.d_id = d.d_id " +
                 "WHERE r.u_id = " + uid;

    String[] headers = {"ID", "Date", "Dog Adopted", "Note"};
    String[] columns = {"r_id", "r_date", "d_name", "r_description"};

    db.viewRecords(sql, headers, columns);

    // Back option (same style as your other menus)
    System.out.print("\nPress 'y' to go back or 'n' to exit: ");
    String opt = sc.next();

    while (!opt.equalsIgnoreCase("y") && !opt.equalsIgnoreCase("n")) {
        System.out.println("Invalid choice! Enter 'y' or 'n' only.");
        System.out.print("Press 'y' to return or 'n' to exit: ");
        opt = sc.next();
    }

    if (opt.equalsIgnoreCase("y")) {
        Customer();
    } else {
        System.exit(0);
    }
}
    
    
    /*public void transactionRecord() {
        
        Scanner sc = new Scanner(System.in);
        config db = new config();
        
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String date = today.format(formatter);
        //diri
        int loggedInUserId = main.loggedInUserId;
        
        System.out.print("Date of Transaction: " + date);
        System.out.println("");
        System.out.print("Enter Dog ID: ");
        int did = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter Record Note(optional, put N/A if NONE): ");
        String description = sc.nextLine();
        
        String sql = "INSERT INTO records_tbl( r_date, d_id, u_id, r_description) VALUES( ?, ? ,?, ?)";

        db.addRecord(sql, date, did, loggedInUserId, description);
        
        
        
    }*/

    public void transactionRecord() {
    Scanner sc = new Scanner(System.in);
    config db = new config();

    LocalDate today = LocalDate.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
    String date = today.format(formatter);

    int loggedInUserId = main.loggedInUserId;

    System.out.println("Date of Transaction: " + date);
    int id;

    while (true) {
        while (true) {
        System.out.print("Enter Dog ID: ");

                    if (sc.hasNextInt()) {  
                        id = sc.nextInt();
                        sc.nextLine(); 
                    break;
                    } else {
                        System.out.println("Invalid input! Please enter numbers only.");
                        sc.nextLine(); 
                    }
                }
        
    
        String qry = "SELECT * FROM dog_tbl WHERE d_id = ?";
        java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, id);

        if (result.isEmpty()) {
            // Dog ID not found
            System.out.println("Dog ID not found. Please enter a valid Dog ID.");
            continue;
        }

        //check if gi adopt or wa
        String status = result.get(0).get("d_status").toString();

        if (status.equalsIgnoreCase("Adopted")) {
            System.out.println("Dog is already adopted. Please pick another dog.");
            continue; 
        } else if (status.equalsIgnoreCase("Unadopted")) {
            //Dog kay available then mo stop ang loop
            break;
        } else {
            System.out.println("Invalid status in the database. Contact the admin.");
            continue;
        }
    }


    System.out.print("Enter Record Note (optional, put N/A if NONE): ");
    String description = sc.nextLine();


    String sql = "INSERT INTO records_tbl(r_date, d_id, u_id, r_description) VALUES(?, ?, ?, ?)";
    db.addRecord(sql, date, id, loggedInUserId, description);

    sql = "UPDATE dog_tbl SET d_status = ? WHERE d_id = ?";
    db.updateRecord(sql, "Adopted", id);

    System.out.println("Successfully adopted.");
}
    
    public void Customer(){
        int option = 0;
        
        Scanner sc = new Scanner(System.in);
        config db = new config();
        
        

        
        boolean validInput = false;
                
                while (!validInput) {
                    System.out.print("\n");
                    System.out.println("Welcome Customer!");
                    System.out.println("1. View Dogs");
                    System.out.println("2. Make transactions");
                    System.out.println("3. View your transaction");
                    System.out.println("4. Logout");
                    System.out.print("Enter choice: ");

                try {
                    option = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    validInput = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numbers only that are in option .");
                    sc.nextLine(); // clear wrong input
                    }
                
                
                }

        
        switch(option){
            
            case 1:
                
                viewDogs();
                
                System.out.print("Press 'y' to continue or 'n' to close: ");
                String choice = sc.next();
                    
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to continue or 'n' to exit: ");
                    choice = sc.next();
                    
                    }
                    
                    if (choice.equalsIgnoreCase("y")) {
                        Customer();
                    }else{
                        System.exit(0);
                    }
                
            break;
            
            case 2:
                
                viewDogs();
                
                transactionRecord();
                
            break;
            
            case 3:
                
                transac();
                
            break;
            
            case 4:
                
                first();

                
            break;
            
            default:
                
                Customer();
                
        }
        
    }
    
}
