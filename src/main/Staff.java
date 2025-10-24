/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.config;
import java.util.Scanner;
import static main.main.first;
import static main.main.viewDogs;


public class Staff {
    
    Scanner sc = new Scanner(System.in);
    config db = new config();
    
    
    public void insertDog() {

                Scanner sc = new Scanner(System.in);
                config db = new config();
                
                int option = 0;

                
                while (true) {
                        System.out.print("Enter number of dogs to add: ");
                        
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Please enter numbers only.");
                            sc.nextLine(); 
                            continue; 
                        }

                        option = sc.nextInt();
                        sc.nextLine(); 
                        

                for (int i = 1; i <= option; i++) {
                System.out.println("\n--- Enter details for Dog " + i + " ---");

                System.out.print("Enter dog name: ");
                String name = sc.nextLine();
                System.out.print("Enter dog breed: ");
                String breed = sc.nextLine();
                System.out.print("Enter dog age: ");
                String age = sc.nextLine();
                System.out.print("Enter dog gender: ");
                String gender = sc.nextLine();
                System.out.print("Enter dog health: ");
                String health = sc.nextLine();
                    System.out.println("Wait until succesfull message before you continue...");
                //sc.nextLine();
                //System.out.print("");
                //String sta = sc.nextLine();
                //sc.nextLine();
                

                String sql = "INSERT INTO dog_tbl(d_name, d_breed, d_age, d_gender, d_health, d_status) VALUES(?, ?, ?, ? ,?, ?)";

                db.addRecord(sql, name, breed, age, gender, health, "Unadopted");

                //System.out.println("Dog " + i + " added successfully!");

                }

                String choice;
                System.out.print("Press 'y' to continue or 'n' to close: ");
                choice = sc.next();

                while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {

                System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                System.out.print("Press 'y' to update another dog or 'n' to return: ");
                choice = sc.next();

                }

                if (choice.equalsIgnoreCase("y")) {
                    Staff staff = new Staff();
                    staff.Staff();
                }else{
                    System.exit(0);
                }

                }       
}            
    
    
    public void Staff(){
        
        int option = 0;
        
        String choice;
        
        boolean sakto = false;
        
        while (!sakto) {
            
            System.out.println("\n");
            System.out.println("------------------------------------------");
            System.out.println("WELCOME TO STAFF DASHBOARD!");
            System.out.print("------------------------------------------");
            System.out.print("\n");
            
            System.out.println("1. Add New Dog");
            System.out.println("2. View All Dogs");
            System.out.println("3. Update");
            System.out.println("4. Remove/Delete Dog");
            System.out.println("5. Exit");
            System.out.print("Enter Option: ");
            
            
             try {
                    option = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    sakto = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numbers only (1-3).");
                    sc.nextLine(); // clear wrong input
                    }
                
                
                }
           

            switch(option){
                case 1:

                    insertDog();

                break;

                case 2:
                        
                    viewDogs();
                        
                    System.out.print("Press 'y' to continue or 'n' to close: ");
                    choice = sc.next();
                    
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();
                    
                    }
                    
                    if (choice.equalsIgnoreCase("y")) {
                        Staff();
                    }else{
                        System.exit(0);
                    }
     
                    break;

                case 3:
                        
                    viewDogs();
                    int id = 0;

                    while (true) {
                        System.out.print("Enter ID to update: ");

                        // Check if input is a number
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Please enter numbers only.");
                            sc.nextLine(); 
                            continue; 
                        }

                        id = sc.nextInt();
                        sc.nextLine(); 

                        
                        String qry = "SELECT * FROM dog_tbl WHERE d_id = ?";
                        java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, id);

                        if (result.isEmpty()) {
                            System.out.println("Dog ID not found. Please enter a valid Dog ID.");
                            continue; 
                        }
                        break;
                    }

                    
                   
                    
                    System.out.print("Enter new dog name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter dog breed: ");
                    String breed = sc.nextLine();
                    System.out.print("Enter dog age: ");
                    String age = sc.nextLine();
                    System.out.print("Enter dog gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter dog health: ");
                    String health = sc.nextLine();
                    
                        
                    String qry = "UPDATE dog_tbl SET d_name = ?, d_breed = ?, d_age = ?, d_gender = ?, d_health = ?  WHERE d_id = ?";
                    db.updateRecord(qry, name, breed, age, gender, health, id);

                    
                    
                    System.out.print("Press 'y' to continue or 'n' to close: ");
                    choice = sc.next();
                    
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();
                    
                    }
                    
                    if (choice.equalsIgnoreCase("y")) {
                        Staff();
                    }else{
                        System.exit(0);
                    }
     
                break;
                
                case 4:

                    viewDogs();
                    
                    while (true) {
                        System.out.print("Enter ID to delete: ");

                        // Check if input is a number
                        if (!sc.hasNextInt()) {
                            System.out.println("Invalid input! Please enter numbers only.");
                            sc.nextLine(); 
                            continue; 
                        }

                        id = sc.nextInt();
                        sc.nextLine(); 

                        
                        qry = "SELECT * FROM dog_tbl WHERE d_id = ?";
                        java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, id);

                        if (result.isEmpty()) {
                            System.out.println("Dog ID not found. Please enter a valid Dog ID.");
                            continue; 
                        }
                        break;
                    }
                    
                    qry = "DELETE FROM dog_tbl WHERE d_id = ?";
                    db.deleteRecord(qry, id);
                    
                    System.out.print("Press 'y' to continue or 'n' to close: ");
                    choice = sc.next();
                    
                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {
                    
                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();
                    
                    }
                    
                    if (choice.equalsIgnoreCase("y")) {
                        Staff();
                    }else{
                        System.exit(0);
                    }
                    

                break;

                case 5:

                    first();

                break;

                default:

                    Staff();

            }
        
    }
    
}
