
package Main;

import config.config;
import java.util.Scanner;
import mainMenu.mainMenu;


public class Main {
    
    public static Scanner inp = new Scanner(System.in);
    public static int uid;
    
    public static void main(String[] args) {
        
        System.out.println("\n=============================");
        System.out.println("CONCERT TICKET RESERVATION");
        System.out.println("=============================");
        
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        
        System.out.print("\nChoose an option: ");
        String option = inp.nextLine();
        
        mainMenu mm = new mainMenu();
        
        switch(option){
            
            case "1":
                mm.login();
                break;
                
            case "2":
                mm.register();
                break;
                
            case "3":
                System.out.println("Exit");
                break;
        }
        
    }
    
    public static void adminMenu(){
        
        String res;
        do{
            System.out.println("\n==============");
            System.out.println("ADMIN MENU");
            System.out.println("=============");

            System.out.println("1. View All User");
            System.out.println("2. Manage Concerts, User & Booking");
            System.out.println("3. View All Bookings");
            System.out.println("4. Logout");
            
            System.out.print("\nChoose an option: ");
            String option = inp.nextLine();

            adminMenu am = new adminMenu();
            config conf = new config();
            
            switch(option){

                case "1":
                    am.viewUser();
                    break;

                case "2":
                    am.manageConcert();
                    break;

                case "3":
                    conf.viewBooking();
                    break;
                    
                case "4":
                    main(null);
                    return;
                    
            }
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
        return;
    }
    
    public static void customerMenu(){
        
        String res;
        do{
            System.out.println("\n==============");
            System.out.println("COSTUMER MENU");
            System.out.println("=============");

            System.out.println("1. View Available Concerts");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Bookings");
            System.out.println("4. Edit Profile");
            System.out.println("5. Cancel Booking");
            System.out.println("6. Logout");

            System.out.print("\nChoose an option: ");
            String option = inp.nextLine();

            customerMenu cm = new customerMenu();
            adminMenu am = new adminMenu();
            config conf = new config();

            switch(option){

                case "1":
                    am.viewConcert();
                    break;

                case "2":
                    am.viewConcert();
                    cm.bookTicket(uid);
                    break;

                case "3":
                    conf.viewMyBookings(uid);
                    break;
                    
                case "4":
                    cm.editProfile(uid);
                    break;
                    
                case "5":
                    conf.viewMyBookings(uid);
                    cm.cancelBooking();
                    break;

                case "6":
                    main(null); 
                    return;
                    
            }
            System.out.print("\nDo you want to continue? (yes/no) no - Logout: ");
            res = inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
        return;
    }
    
    public static void organizerMenu(){
        
        String res;
        do{
            System.out.println("\n===============");
            System.out.println("ORGANIZER MENU");
            System.out.println("==============");

            System.out.println("1. Add My Concert");
            System.out.println("2. Edit My Concert");
            System.out.println("3. View My Concerts");
            System.out.println("4. View Bookings for My Concerts");
            System.out.println("5. Logout");

            System.out.print("\nChoose an option: ");
            String option = inp.nextLine();
            
            organizerMenu om = new organizerMenu();
            config conf = new config();
            
            switch(option){
                
                case "1":
                    om.addMyConcert(uid);
                    break;
                    
                case "2":
                    conf.viewMyConcert(uid);
                    om.editMyConcert();
                    break;
                    
                case "3":
                    conf.viewMyConcert(uid);
                    break;
                
                case "4":
                    om.viewBookingsForMyConcerts(uid);
                    break;
                    
                case "5":
                    main(null);
                    return;
            }
            System.out.print("\nDo you want to continue? (yes/no) no - Logout: ");
            res = inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        main(null);
        return;
    }
    
}
