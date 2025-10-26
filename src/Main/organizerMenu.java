
package Main;

import config.config;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class organizerMenu {
    
    public void viewBookingsForMyConcerts(int userId) {
    config conf = new config();

    System.out.println("\n=======================================");
    System.out.println("VIEW BOOKINGS FOR MY CONCERTS");
    System.out.println("=======================================");

    String sql = "SELECT b.b_id, u.u_name AS customer_name, u.u_email AS customer_email, " +
                 "c.c_artist, c.c_venue, c.c_date, c.c_time, b.b_quantity, b.b_status, b.b_date " +
                 "FROM tbl_booking b " +
                 "JOIN tbl_concert c ON b.c_id = c.c_id " +
                 "JOIN tbl_user u ON b.u_id = u.u_id " +
                 "WHERE c.u_id = ? " +
                 "ORDER BY c.c_date DESC, b.b_date DESC";

    try (Connection conn = conf.connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, userId);

        try (ResultSet rs = pstmt.executeQuery()) {

            System.out.println("----------------------------------------------------------------------------------------------------------------------------");
            System.out.printf("%-10s | %-20s | %-25s | %-20s | %-15s | %-10s | %-8s | %-8s | %-10s | %-20s |\n",
                              "BookID", "Customer Name", "Customer Email", "Artist", "Venue", "Date", "Time", "Qty", "Status", "Booking Date");
            System.out.println("----------------------------------------------------------------------------------------------------------------------------");

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                System.out.printf("%-10d | %-20s | %-25s | %-20s | %-15s | %-10s | %-8s | %-8d | %-10s | %-20s |\n",
                                  rs.getInt("b_id"),
                                  rs.getString("customer_name"),
                                  rs.getString("customer_email"),
                                  rs.getString("c_artist"),
                                  rs.getString("c_venue"),
                                  rs.getString("c_date"),
                                  rs.getString("c_time"),
                                  rs.getInt("b_quantity"),
                                  rs.getString("b_status"),
                                  rs.getString("b_date"));
            }

            if (!hasData) {
                System.out.println("\nNo bookings found for your concerts.                                                                                |");
            }

            System.out.println("----------------------------------------------------------------------------------------------------------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error fetching bookings: " + e.getMessage());
    }
}

    
    public void editMyConcert(){
        
        config conf = new config();
        
        System.out.println("\n======================");
        System.out.println("VIEW MY CONCERT");
        System.out.println("======================");
        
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
    
    public void addMyConcert(int userId){
        
        System.out.println("\n======================");
        System.out.println("ADD MY CONCERT");
        System.out.println("======================");

        System.out.print("Enter Artist: ");
        String artist = Main.inp.nextLine();
        
        System.out.print("Enter Venue: ");
        String venue = Main.inp.nextLine();
        
        System.out.print("Date (YYYY-MM-DD): ");
        String date = Main.inp.nextLine();
        
        System.out.print("Time (HH-MM): ");
        String time = Main.inp.nextLine();
        
        System.out.print("Available Seats: ");
        int seats = Main.inp.nextInt();
        Main.inp.nextLine();
        
        config conf = new config();
        String sql = "INSERT INTO tbl_concert (c_artist, c_venue, c_date, c_time, c_availableSeats, u_id) VALUES (?, ?, ?, ?, ?, ?)";
        conf.addRecord(sql, artist, venue, date, time, seats, userId);
        
        System.out.println("\nAdded Concert Successful");
       
    }
    
}
