
package Main;

import config.config;
import Main.Main;
import java.util.List;
import java.util.Map;

public class customerMenu {
    
    public void editProfile(int userId) {
        config conf = new config();
 
        String checkSql = "SELECT u_name, u_email FROM tbl_user WHERE u_id = ?";
        List<Map<String, Object>> user = conf.fetchRecords(checkSql, userId);

        if (user.isEmpty()) {
            System.out.println("User not found.");
            return;
        }

        String currentName = user.get(0).get("u_name").toString();
        String currentEmail = user.get(0).get("u_email").toString();

        System.out.println("\n===================");
        System.out.println("EDIT PROFILE");
        System.out.println("===================");
        System.out.println("Leave blank to keep current value.\n");

        System.out.println("Current Name: " + currentName);
        System.out.print("Enter New Name: ");
        String newName = Main.inp.nextLine();
        if (newName.trim().isEmpty()) newName = currentName;

        System.out.println("Current Email: " + currentEmail);
        System.out.print("Enter New Email: ");
        String newEmail = Main.inp.nextLine();
        if (newEmail.trim().isEmpty()) newEmail = currentEmail;

        System.out.print("Change Password? (yes/no): ");
        String changePass = Main.inp.nextLine();

        String newPasswordHash = null;
        if (changePass.equalsIgnoreCase("yes")) {
            System.out.print("Enter new password: ");
            String newPass = Main.inp.nextLine();
            newPasswordHash = conf.hashPassword(newPass);
        }

        String updateSql;
        if (newPasswordHash != null) {
            updateSql = "UPDATE tbl_user SET u_name = ?, u_email = ?, u_password = ? WHERE u_id = ?";
            conf.updateRecord(updateSql, newName, newEmail, newPasswordHash, userId);
        } else {
            updateSql = "UPDATE tbl_user SET u_name = ?, u_email = ? WHERE u_id = ?";
            conf.updateRecord(updateSql, newName, newEmail, userId);
        }

        System.out.println("\nProfile updated successfully!");
    }
    
    public void cancelBooking(){
        
        config conf = new config();
        
         System.out.println("\n===================");
        System.out.println("CANCEL BOOKING");
        System.out.println("===================");

        System.out.print("Enter Booking ID to cancel: ");
        int bid = Main.inp.nextInt();
        Main.inp.nextLine();

        String bookingSql = "SELECT b.b_status, b.b_quantity, b.c_id, c.c_availableSeats " +
                            "FROM tbl_booking b " +
                            "JOIN tbl_concert c ON b.c_id = c.c_id " +
                            "WHERE b.b_id = ?";
        java.util.List<java.util.Map<String, Object>> bookingResult = conf.fetchRecords(bookingSql, bid);

        if (bookingResult.isEmpty()) {
            System.out.println("Invalid Booking ID. Please try again.");
            return;
        }

        Map<String, Object> booking = bookingResult.get(0);
        String status = booking.get("b_status").toString();

        if (status.equalsIgnoreCase("Cancelled")) {
            System.out.println("This booking is already cancelled.");
            return;
        }

        int quantity = Integer.parseInt(booking.get("b_quantity").toString());
        int concertId = Integer.parseInt(booking.get("c_id").toString());
        int availableSeats = Integer.parseInt(booking.get("c_availableSeats").toString());

        int updatedSeats = availableSeats + quantity;

        String updateSeatsSql = "UPDATE tbl_concert SET c_availableSeats = ? WHERE c_id = ?";
        conf.updateRecord(updateSeatsSql, updatedSeats, concertId);

        String cancelBookingSql = "UPDATE tbl_booking SET b_status = ? WHERE b_id = ?";
        conf.updateRecord(cancelBookingSql, "Cancelled", bid);

        System.out.println("\nBooking cancelled successfully!");
        System.out.println("Restored " + quantity + " seats to the concert.");
        
    }
    
    public void bookTicket(int uid){
        
        config conf = new config();

        System.out.println("\n==============");
        System.out.println("BOOK TICKET");
        System.out.println("=============");
        
        System.out.print("\nEnter Concert ID to book: ");
        int concertId = Main.inp.nextInt();
        Main.inp.nextLine();

        System.out.print("Enter number of tickets to reserve: ");
        int quantity = Main.inp.nextInt();
        Main.inp.nextLine();

        conf.bookTicket(uid, concertId, quantity);
    }
    
}
