
package Main;

import config.config;
import Main.Main;
import static Main.Main.inp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class adminMenu {
    
    public void viewUser(){
        
        config conf = new config();
        
        String concertQuery = "SELECT * FROM tbl_user";
        String[] concertHeaders = {"UID", "Name", "Contact", "Email", "Type", "Status"};
        String[] concertColumns = {"u_id", "u_name", "u_contact", "u_email", "u_type", "u_status"};
        
        conf.viewRecords(concertQuery, concertHeaders, concertColumns);
    }
    
    public void editConcert(){
        
        config conf = new config();
        
        System.out.println("\n=============");
        System.out.println("EDIT CONCERT");
        System.out.println("============");
        
        System.out.print("Enter Concert ID to Edit: ");
        int cid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_concert WHERE c_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = conf.fetchRecords(checkQry, cid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        System.out.print("Enter New Artist: ");
        String artist = Main.inp.nextLine();
        
        System.out.print("Enter New Venue: ");
        String venue = Main.inp.nextLine();
        
        System.out.print("Enter New Date (YYYY-MM-DD): ");
        String date = Main.inp.nextLine();
        
        System.out.print("Enter New Time (HH-MM): ");
        String time = Main.inp.nextLine();
        
        System.out.print("Enter New Available Seats: ");
        int seats = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String sqlUpdate = "UPDATE tbl_concert SET c_artist = ?, c_venue = ?, c_date = ?, c_time = ?, c_availableSeats = ? WHERE c_id = ?";
        conf.updateRecord(sqlUpdate, artist, venue, date, time, seats, cid);
        
    }
    
    public void viewBooking() {
    config conf = new config();

    String sql = "SELECT b.b_id, u.u_name, u.u_email, c.c_artist, c.c_venue, " +
                 "c.c_date, c.c_time, b.b_quantity, b.b_status, b.b_date " +
                 "FROM tbl_booking b " +
                 "JOIN tbl_user u ON b.u_id = u.u_id " +
                 "JOIN tbl_concert c ON b.c_id = c.c_id " +
                 "WHERE b_status = 'Reserved' "+
                 "ORDER BY b.b_date ASC";

    try (Connection conn = conf.connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {

        System.out.println("----------------------------------------------------------------------------------------------------------");
        System.out.printf("%-10s | %-20s | %-25s | %-20s | %-20s | %-14s | %-5s | %-10s | %-20s |\n",
                          "BookingID", "User Name", "User Email", "Artist", "Venue", "Concert Date", "Time", "Qty", "Status");
        System.out.println("----------------------------------------------------------------------------------------------------------");

        boolean hasData = false;
        while (rs.next()) {
            hasData = true;
            System.out.printf("%-10d | %-20s | %-25s | %-20s | %-20s | %-14s | %-5s | %-10d | %-20s |\n",
                              rs.getInt("b_id"),
                              rs.getString("u_name"),
                              rs.getString("u_email"),
                              rs.getString("c_artist"),
                              rs.getString("c_venue"),
                              rs.getString("c_date"),
                              rs.getString("c_time"),
                              rs.getInt("b_quantity"),
                              rs.getString("b_status"));
        }

        if (!hasData) {
            System.out.println("No bookings found.");
        }

        System.out.println("----------------------------------------------------------------------------------------------------------");

    } catch (SQLException e) {
        System.out.println("Error fetching bookings: " + e.getMessage());
    }
}

    
    public void addConcert(int organizerId) {
        System.out.println("\n=============");
        System.out.println("ADD CONCERT");
        System.out.println("=============");

        System.out.print("Enter Artist: ");
        String artist = Main.inp.nextLine();

        System.out.print("Enter Venue: ");
        String venue = Main.inp.nextLine();

        System.out.print("Date (YYYY-MM-DD): ");
        String date = Main.inp.nextLine();

        System.out.print("Time (HH:MM): ");
        String time = Main.inp.nextLine();

        System.out.print("Available Seats: ");
        int seats = Main.inp.nextInt();
        Main.inp.nextLine();

        config conf = new config();

        String sql = "INSERT INTO tbl_concert (c_artist, c_venue, c_date, c_time, c_availableSeats, u_id) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        conf.addRecord(sql, artist, venue, date, time, seats, organizerId);

        System.out.println("\nConcert added successfully!");
 }
    
    public void viewConcert(){
        
        config conf = new config();

        String concertQuery = 
            "SELECT c.c_id, c.c_artist, c.c_venue, c.c_date, c.c_time, " +
            "c.c_availableSeats, u.u_name AS added_by " +
            "FROM tbl_concert c " +
            "JOIN tbl_user u ON c.u_id = u.u_id " +
            "ORDER BY c.c_date DESC";

        String[] concertHeaders = {"Concert ID", "Artist", "Venue", "Date", "Time", "Available Seats", "Added By"};
        String[] concertColumns = {"c_id", "c_artist", "c_venue", "c_date", "c_time", "c_availableSeats", "added_by"};

        conf.viewRecords(concertQuery, concertHeaders, concertColumns);
    }
    
    public void deleteConcert(){
        
        config conf = new config();
        
        System.out.println("\n===============");
        System.out.println("DELETE CONCERT");
        System.out.println("==============");
        
        System.out.print("Enter Concert ID to Delete: ");
        int cid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_concert WHERE c_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = conf.fetchRecords(checkQry, cid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String sqlDelete = "DELETE FROM tbl_concert WHERE c_id = ?";
        conf.deleteRecord(sqlDelete, cid);
        
    }
    
    public void approveUser(){
       
        viewUser();
        System.out.println("\n=============");
        System.out.println("APPROVE USER");
        System.out.println("============");
        
        System.out.print("Enter Id to Approve: ");
        int uid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        config conf = new config();
        
        String checkQry = "SELECT * FROM tbl_user WHERE u_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = conf.fetchRecords(checkQry, uid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String currentStatus = checkResult.get(0).get("u_status").toString();
        
        if ("Approve".equalsIgnoreCase(currentStatus)) {
            System.out.println("This account is already approved.");
            return;
        }
        
        String sqlUpdate = "UPDATE tbl_user SET u_status = ? WHERE u_id = ?";
        conf.updateRecord(sqlUpdate, "Approve", uid);
        System.out.println("User account approved successfully!");
    }
    
    public void approveBooking(){
        
        config conf = new config();
        
        System.out.println("\n===============");
        System.out.println("APPROVE BOOKING");
        System.out.println("===============");
        
        System.out.print("Enter Booking ID to Confirm booking: ");
        int bid = Main.inp.nextInt();
        Main.inp.nextLine();
        
        String checkQry = "SELECT * FROM tbl_booking WHERE b_id = ?";
        java.util.List<java.util.Map<String, Object>> checkResult = conf.fetchRecords(checkQry, bid);

        if (checkResult.isEmpty()) {
            System.out.println("Invalid ID. User not found.");
            return;
        }
        
        String sqlUpdate = "UPDATE tbl_booking SET b_status = ? WHERE b_id = ?";
        conf.updateRecord(sqlUpdate, "Confirm", bid);
    }
    
    public void manageConcert(){
        
        String res;
        do{
            System.out.println("\n==============================");
            System.out.println("MANAGE CONCERT, USER & BOOKING");
            System.out.println("==============================");

            System.out.println("1. Approve User");
            System.out.println("2. Add Concert");
            System.out.println("3. View Concert List");
            System.out.println("4. Edit Concert");
            System.out.println("5. Delete Concert");
            System.out.println("6. Approve Costomer Booking");
            System.out.println("7. Back");

            System.out.print("\nChoose an option: ");
            String option = Main.inp.nextLine();
            
            switch(option){

                case "1":
                    approveUser();
                    break;

                case "2":
                    addConcert(Main.uid);
                    break;

                case "3":
                    viewConcert();
                    break;

                case "4":
                    viewConcert();
                    editConcert();
                    break;

                case "5":
                    viewConcert();
                    deleteConcert();
                    break;
                    
                case "6":
                    viewBooking();
                    approveBooking();
                    break;
                   
                case "7":
                    Main.adminMenu();
                    return;
            }
            
            System.out.print("\nDo you want to continue? (yes/no): ");
            res = inp.nextLine();
        }while(res.equals("yes") || res.equals("1"));
        Main.adminMenu();
    }
}
