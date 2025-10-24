    package main;

    import config.config;
    import java.util.Scanner;
    import java.time.LocalDate;
    import java.time.format.DateTimeFormatter;

    public class main {
        
        public static int loggedInUserId;

        public static void viewDogs() {
            config db = new config();
            String votersQuery = "SELECT * FROM dog_tbl";
            String[] votersHeaders = {"ID", "Name", "Dog Breed", "Dog Age", "Dog Gender", "Dog Health", "Adoption Status"};
            String[] votersColumns = {"d_id", "d_name", "d_breed", "d_age", "d_gender", "d_health", "d_status"};

            db.viewRecords(votersQuery, votersHeaders, votersColumns);
        }

        public static void viewUsers() {
            config db = new config();
            String votersQuery = "SELECT * FROM user_tbl";
            String[] votersHeaders = {"ID", "Name", "Contacts", "Age", "Role", "Status"};
            String[] votersColumns = {"u_id", "u_name", "u_contacts", "u_age", "u_role", "u_status"};

            db.viewRecords(votersQuery, votersHeaders, votersColumns);
        }

        public static void viewTransaction() {
            config db = new config();
            String votersQuery = "SELECT * FROM records_tbl";
            String[] votersHeaders = {"ID", "Transaction Date", "Dog ID", "User ID", "Transaction Description"};
            String[] votersColumns = {"r_id", "r_date", "d_id", "u_id", "r_description"};

            db.viewRecords(votersQuery, votersHeaders, votersColumns);
        }


        public static void views() {
            
            int cho = 0;

            Scanner sc = new Scanner(System.in);
            
            boolean sakto = false;
            
            while(!sakto){
                
            System.out.println("");
            System.out.print("VIEWING OF DATAS");
            System.out.println("1. View Users");
            System.out.println("2. View Dogs");
            System.out.println("3. View Transactions");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");
            //System.out.println("");
            
            try {
                    cho = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    sakto = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numbers only (1-3).");
                    sc.nextLine(); // clear wrong input
                    }
            
                }
            

            switch(cho){

                case 1:

                    viewUsers();

                    System.out.print("Press 'y' to continue or 'n' to close: ");
                    String choice = sc.next();

                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {

                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();

                    }

                     if (choice.equalsIgnoreCase("y")) {
                            views();
                        }else{
                            System.exit(0);
                        }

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
                            views();
                        }else{
                            System.exit(0);
                        }

                break;

                case 3:

                    viewTransaction();

                    System.out.print("Press 'y' to continue or 'n' to close: ");
                    choice = sc.next();

                    while (!choice.equalsIgnoreCase("y") && !choice.equalsIgnoreCase("n")) {

                    System.out.println("Invalid choice! Please press only 'y' or 'n'.");
                    System.out.print("Press 'y' to update another dog or 'n' to return: ");
                    choice = sc.next();

                    }

                      if (choice.equalsIgnoreCase("y")) {
                            views();
                        }else{
                            System.exit(0);
                        }

                break;

                case 4:

                    Admin admin = new Admin();
                    admin.Admin();

                break;

                default:

                    System.out.println("Invalid option!");
                    views();

            }

        }

        public static void adminstaff( String type, String stat, int loggedId ) {

            Scanner sc = new Scanner(System.in);
            config db = new config();

            System.out.println("LOGIN SUCCESS!");
            
            //para masulod siya ni customer
            main.loggedInUserId = loggedId;

                                        if(type.equals("Admin")){
                                            Admin admin = new Admin();
                                            admin.Admin();
                                            //diri to sa admin
                                        }else if(type.equals("Staff")){

                                            //System.out.println("WELCOME TO STAFF DASHBOARD!");

                                            Staff staff = new Staff();
                                            staff.Staff();

                                        }else if(type.equals("Customer")){

                                            Customer customer = new Customer();
                                            customer.Customer();

                                        }


        }

        public static void first() {
            int choice = 0;
            char cont;

            Scanner sc = new Scanner(System.in);
            config db = new config();

            do {
                
///////////////////////////////diri

                boolean validInput = false;
                
                while (!validInput) {
                    System.out.print("\n");
                    System.out.println("===== MAIN MENU =====");
                    System.out.println("1. Login");
                    System.out.println("2. Register");
                    System.out.println("3. Exit");
                    System.out.print("Enter choice: ");

                try {
                    choice = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    validInput = true;
                } catch (Exception e) {
                    System.out.println("Invalid input! Please enter numbers only (1-3).");
                    sc.nextLine(); // clear wrong input
                    }
                
                
                }
///////////////////////////////diri

                
                switch (choice) {
                    case 1:

                        System.out.print("Enter email: ");
                        String contacts = sc.next();
                        System.out.print("Enter Password: ");
                        String pass = sc.next();

                        String hashpass = db.hashPassword(pass);

                        while (true) {

                                String qry = "SELECT * FROM user_tbl WHERE u_contacts = ? AND u_pass = ?";
                                java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, contacts, hashpass);
                                if (result.isEmpty()) {
                                    System.out.println("INVALID CREDENTIALS");
                                    break;
                                } else {
                                    java.util.Map<String, Object> user = result.get(0);
                                    String stat = user.get("u_status").toString();
                                    String type = user.get("u_role").toString();
                                    

                                    //diri kay yeah katong ID
                                    int loggedId = Integer.parseInt(user.get("u_id").toString()); //pagkuha sa ID para sa katong ID niya iyang makuha ug di niya e type pa

                                    if(stat.equals("Pending")){
                                        System.out.println("Account is Pending, Contact the Admin! tel. no. 09750788092");
                                        break;
                                    }else if(stat.equals("Declined")){
                                        System.out.println("Account Declined!");
                                        break;
                                    }else{
                                        adminstaff(type, stat, loggedId);
                                    }

                                }
                            }

                        break;

                    case 2:

                        System.out.print("Enter user name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter user email: ");
                        String conta = sc.next();

                            while (true) {

                                String qry = "SELECT * FROM user_tbl WHERE u_contacts = ?";
                                java.util.List<java.util.Map<String, Object>> result = db.fetchRecords(qry, conta);

                                if (result.isEmpty()) {
                                    break;
                                } else {
                                    System.out.print("Email already exists, Enter other Email: ");
                                    conta = sc.next();
                                }

                            }

                        System.out.print("Enter user age: ");
                        String age = sc.next();

                        System.out.print("Enter user Type (1 - Admin/2 - Staff/3 - Customer): ");
                        int role = sc.nextInt();

                            while(role < 1 || role > 3){

                                System.out.print("Type not found only choose 1 for Admin, 2 for Staff, and 3 for Customer: ");
                                role = sc.nextInt();

                            }
                            String tp = "";

                            if(role == 1){
                                tp = "Admin";
                            }else if(role == 2){
                                tp = "Staff";
                            }else{
                                tp = "Customer";
                            }



                        System.out.print("Enter Password: ");
                        String pas = sc.next();

                        String hashedPassword = db.hashPassword(pas);



                        String sql = "INSERT INTO user_tbl(u_name, u_contacts, u_age, u_role, u_status, u_pass) VALUES ( ?, ?, ?, ?, ?, ?)";
                        db.addRecord(sql, name, conta, age, tp, "Pending", hashedPassword);
                        break;

                    case 3:

                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

                while(true){
                System.out.print("Do you want to continue? (Y/N): ");
                cont = sc.next().charAt(0);
                if (cont == 'Y' || cont == 'y' || cont == 'N' || cont == 'n') break;
                System.out.println("Invalid input! Please enter only Y or N.");
                }

            } while (cont == 'Y' || cont == 'y');

            System.out.println("Thank you! Program ended.");
        }


        public static void main(String[] args) {

         first();

        }

    }