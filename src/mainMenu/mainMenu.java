
package mainMenu;

import Main.Main;
import config.config;
import java.util.Map;

public class mainMenu {
    
    public void register(){
        
        config conf = new config();
        
        System.out.println("\n=================");
        System.out.println("REGISTER");
        System.out.println("=================");
        
        System.out.print("Enter Fullname: ");
        String fname = Main.inp.nextLine();
        
        System.out.print("Enter Contact Number: ");
        String contact = Main.inp.nextLine();
        
        System.out.print("Create Password: ");
        String pass = Main.inp.nextLine();
        
        System.out.print("Enter Email: ");
        String email = Main.inp.nextLine();
        
        while(true){
            String qry = "SELECT * FROM tbl_user WHERE u_email = ?";
            java.util.List<java.util.Map<String, Object>> result = conf.fetchRecords(qry, email);

            if (result.isEmpty()) {
                break;
            } else {
                System.out.print("Email already exists, Enter other Email: ");
                email = Main.inp.nextLine();
            }
        }
        
        System.out.print("Choose type (1. Admin, 2. Organizer, 3. Customer): ");
        int chooseType = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String type = "";
        
        if(chooseType == 1){
            type = "Admin";
        }else if(chooseType == 2){
            type = "Organizer";
        }else{
            type = "Customer";
        }
        
        String hashPass = conf.hashPassword(pass);
        
        if(chooseType == 1 || chooseType == 2){
            String sql = "INSERT INTO tbl_user (u_name, u_contact, u_password, u_email, u_type, u_status) VALUES (?, ?, ?, ?, ?, ?)";
            conf.addRecord(sql, fname, contact, hashPass, email, type, "Pending");
            System.out.println("\nRegister Successful, Wait for the admin Aproval");
        }else{
            String sql = "INSERT INTO tbl_user (u_name, u_contact, u_password, u_email, u_type, u_status) VALUES (?, ?, ?, ?, ?, ?)";
            conf.addRecord(sql, fname, contact, hashPass, email, type, "Approve");
            System.out.println("\nThankyou for Register My system!");
        }
        
        Main.main(null);
        return;
    }
    
    public void login(){
        
        config conf = new config();
        
        System.out.println("\n==============");
        System.out.println("LOGIN");
        System.out.println("===============");
        
        System.out.print("Enter email: ");
        String email = Main.inp.nextLine();

        System.out.print("Enter password: ");
        String password = Main.inp.nextLine();

        Map<String, Object> user = conf.login(email, password);

        if (user == null) {
            return; 
        }

        int id = (int) user.get("u_id");
        String name = (String) user.get("u_name");
        String role = (String) user.get("u_type");

        Main.uid = id;

        System.out.println("\nWelcome, " + name + "!");
        System.out.println("Role: " + role);

        if (role.equalsIgnoreCase("admin")) {
            Main.adminMenu();
        } else if (role.equalsIgnoreCase("customer")) {
            Main.customerMenu();
        } else if (role.equalsIgnoreCase("organizer")){
            Main.organizerMenu();
        }
    }
}
