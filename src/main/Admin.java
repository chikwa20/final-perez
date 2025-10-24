
package main;

import config.config;
import java.util.Scanner;
import static main.main.first;
import static main.main.viewUsers;
import static main.main.views;


public class Admin {
    
    Scanner sc = new Scanner(System.in);
    config db = new config();
    
    public void Admin(){
        
        int respo = 0;
        int id = 0;
        
        boolean sakto = false;
        
        while (!sakto) {
        
        System.out.println("\n");
        System.out.println("------------------------------------------");
        System.out.println("WELCOME TO ADMIN DASHBOARD");
        System.out.print("------------------------------------------");
        System.out.print("\n");

        System.out.println("1. Approve Account!");
        System.out.println("2. View Tables");
        System.out.println("3. Staff dashboard");
        System.out.println("4. Log-out.");
        System.out.print("Enter option: ");
        
        
        try {
                    respo = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    sakto = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numbers only (1-3).");
                    sc.nextLine(); // clear wrong input
                    }
                
                
                }
        

                switch(respo){
                    case 1:
                        viewUsers();

                        while (true) {
                            System.out.print("Enter ID to Approve/Decline: ");

                            if (!sc.hasNextInt()) {
                                System.out.println("Invalid input! Please enter numbers only.");
                                sc.nextLine(); // clear invalid input
                                continue;
                            }

                            id = sc.nextInt();
                            sc.nextLine(); // clear newline

                            // Check if the ID exists before proceeding
                            String qry = "SELECT * FROM user_tbl WHERE u_id = ?";
                            java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, id);

                            if (result.isEmpty()) {
                                System.out.println("Dog ID not found. Please enter a valid Dog ID.");
                                continue; // loop again to re-enter ID
                            }

                            // If it reaches here, ID is valid — break out of the loop
                            break;
                        }

                        System.out.println("1. Approve");
                        System.out.println("2. Decline");
                        System.out.print("Choice: ");
                        int choice = sc.nextInt();

                        while (choice < 1 || choice > 2) {
                            System.out.println("Invalid choice, pick only 1 or 2: ");
                            choice = sc.nextInt();
                        }

                        String sta = (choice == 1) ? "Approved" : "Declined";

                        String sql = "UPDATE user_tbl SET u_status = ? WHERE u_id = ?";
                        db.updateRecord(sql, sta, id);

                        System.out.print("Press 'y' to continue or 'n' to close: ");
                        String opt = sc.next();

                        while (!opt.equalsIgnoreCase("y") && !opt.equalsIgnoreCase("n")) {
                            System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                            System.out.print("Press 'y' to continue or 'n' to exit: ");
                            opt = sc.next();
                        }

                        if (opt.equalsIgnoreCase("n")) {
                            System.exit(0);
                        }

                        break;

                    case 2:

                    views();
                    System.exit(0);

                    break;

                    case 3: 
                           
                    Staff staff = new Staff();
                    staff.Staff();

                    break;
                    
                    case 4:
                        
                    first();    
                        
                    break;

                    default:
                    System.out.println("Invalid choice.");
                    Admin();

                    }
        
    }

    private void insertDog() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
    
}
