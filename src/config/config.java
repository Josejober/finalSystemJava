
package config;

import java.sql.*;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import Main.Main;

public class config {
    
    public static Connection connectDB() {
        Connection con = null;
        try {
            Class.forName("org.sqlite.JDBC"); // Load the SQLite JDBC driver
            con = DriverManager.getConnection("jdbc:sqlite:concert.db"); // Establish connection
            //System.out.println("Connection Successful");
        } catch (Exception e) {
            System.out.println("Connection Failed: " + e);
        }
        return con;
    }
    
    public void addRecord(String sql, Object... values) {
    try (Connection conn = this.connectDB(); // Use the connectDB method
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        // Loop through the values and set them in the prepared statement dynamically
        for (int i = 0; i < values.length; i++) {
            if (values[i] instanceof Integer) {
                pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
            } else if (values[i] instanceof Double) {
                pstmt.setDouble(i + 1, (Double) values[i]); // If the value is Double
            } else if (values[i] instanceof Float) {
                pstmt.setFloat(i + 1, (Float) values[i]); // If the value is Float
            } else if (values[i] instanceof Long) {
                pstmt.setLong(i + 1, (Long) values[i]); // If the value is Long
            } else if (values[i] instanceof Boolean) {
                pstmt.setBoolean(i + 1, (Boolean) values[i]); // If the value is Boolean
            } else if (values[i] instanceof java.util.Date) {
                pstmt.setDate(i + 1, new java.sql.Date(((java.util.Date) values[i]).getTime())); // If the value is Date
            } else if (values[i] instanceof java.sql.Date) {
                pstmt.setDate(i + 1, (java.sql.Date) values[i]); // If it's already a SQL Date
            } else if (values[i] instanceof java.sql.Timestamp) {
                pstmt.setTimestamp(i + 1, (java.sql.Timestamp) values[i]); // If the value is Timestamp
            } else {
                pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
            }
        }

        pstmt.executeUpdate();
        //System.out.println("Record added successfully!");
    } catch (SQLException e) {
        System.out.println("Error adding record: " + e.getMessage());
    }
}
    
    public void viewRecords(String sqlQuery, String[] columnHeaders, String[] columnNames) {
        // Check that columnHeaders and columnNames arrays are the same length
        if (columnHeaders.length != columnNames.length) {
            System.out.println("Error: Mismatch between column headers and column names.");
            return;
        }

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sqlQuery);
             ResultSet rs = pstmt.executeQuery()) {

            // Print the headers dynamically
            StringBuilder headerLine = new StringBuilder();
            headerLine.append("--------------------------------------------------------------------------------\n| ");
            for (String header : columnHeaders) {
                headerLine.append(String.format("%-20s | ", header)); // Adjust formatting as needed
            }
            headerLine.append("\n--------------------------------------------------------------------------------");

            System.out.println(headerLine.toString());

            // Print the rows dynamically based on the provided column names
            while (rs.next()) {
                StringBuilder row = new StringBuilder("| ");
                for (String colName : columnNames) {
                    String value = rs.getString(colName);
                    row.append(String.format("%-20s | ", value != null ? value : "")); // Adjust formatting
                }
                System.out.println(row.toString());
            }
            System.out.println("--------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error retrieving records: " + e.getMessage());
        }
    }
    
    public void updateRecord(String sql, Object... values) {
        try (Connection conn = this.connectDB(); // Use the connectDB method
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Loop through the values and set them in the prepared statement dynamically
            for (int i = 0; i < values.length; i++) {
                if (values[i] instanceof Integer) {
                    pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
                } else if (values[i] instanceof Double) {
                    pstmt.setDouble(i + 1, (Double) values[i]); // If the value is Double
                } else if (values[i] instanceof Float) {
                    pstmt.setFloat(i + 1, (Float) values[i]); // If the value is Float
                } else if (values[i] instanceof Long) {
                    pstmt.setLong(i + 1, (Long) values[i]); // If the value is Long
                } else if (values[i] instanceof Boolean) {
                    pstmt.setBoolean(i + 1, (Boolean) values[i]); // If the value is Boolean
                } else if (values[i] instanceof java.util.Date) {
                    pstmt.setDate(i + 1, new java.sql.Date(((java.util.Date) values[i]).getTime())); // If the value is Date
                } else if (values[i] instanceof java.sql.Date) {
                    pstmt.setDate(i + 1, (java.sql.Date) values[i]); // If it's already a SQL Date
                } else if (values[i] instanceof java.sql.Timestamp) {
                    pstmt.setTimestamp(i + 1, (java.sql.Timestamp) values[i]); // If the value is Timestamp
                } else {
                    pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
                }
            }

            pstmt.executeUpdate();
            System.out.println("Record updated successfully!");
        } catch (SQLException e) {
            System.out.println("Error updating record: " + e.getMessage());
        }
    }
    
    public void deleteRecord(String sql, Object... values) {
        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            // Loop through the values and set them in the prepared statement dynamically
            for (int i = 0; i < values.length; i++) {
                if (values[i] instanceof Integer) {
                    pstmt.setInt(i + 1, (Integer) values[i]); // If the value is Integer
                } else {
                    pstmt.setString(i + 1, values[i].toString()); // Default to String for other types
                }
            }

            pstmt.executeUpdate();
            System.out.println("Record deleted successfully!");
        } catch (SQLException e) {
            System.out.println("Error deleting record: " + e.getMessage());
        }
    }
    
    public String hashPassword(String password) {
    try {
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
        byte[] hashedBytes = md.digest(password.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        
        // Convert byte array to hex string
        StringBuilder hexString = new StringBuilder();
        for (byte b : hashedBytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) hexString.append('0');
            hexString.append(hex);
        }
        return hexString.toString();
    } catch (java.security.NoSuchAlgorithmException e) {
        System.out.println("Error hashing password: " + e.getMessage());
        return null;
    }
}
    
    public java.util.List<java.util.Map<String, Object>> fetchRecords(String sqlQuery, Object... values) {
    java.util.List<java.util.Map<String, Object>> records = new java.util.ArrayList<>();

    try (Connection conn = this.connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sqlQuery)) {

        for (int i = 0; i < values.length; i++) {
            pstmt.setObject(i + 1, values[i]);
        }

        ResultSet rs = pstmt.executeQuery();
        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        while (rs.next()) {
            java.util.Map<String, Object> row = new java.util.HashMap<>();
            for (int i = 1; i <= columnCount; i++) {
                row.put(metaData.getColumnName(i), rs.getObject(i));
            }
            records.add(row);
        }

    } catch (SQLException e) {
        System.out.println("Error fetching records: " + e.getMessage());
    }

    return records;
}
    
    
    public Map<String, Object> login(String uname, String pass) {
        Map<String, Object> userData = new HashMap<>();
        String sql = "SELECT u_id, u_name, u_type, u_status "
                   + "FROM tbl_user WHERE u_email = ? AND u_password = ?";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            String hashPass = hashPassword(pass);

            pstmt.setString(1, uname);
            pstmt.setString(2, hashPass);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    String status = rs.getString("u_status");

                    if ("Approve".equalsIgnoreCase(status)) {
                        userData.put("u_id", rs.getInt("u_id"));
                        userData.put("u_name", rs.getString("u_name"));
                        userData.put("u_type", rs.getString("u_type"));
                        userData.put("u_status", status);
                        System.out.println("Login successful! Type: " + rs.getString("u_type"));
                    } else {
                        System.out.println("Your account is still pending. Please wait for admin approval.");
                        return null;
                    }
                } else {
                    System.out.println("Invalid email or password.");
                    Main.main(null); 
                }
            }

        } catch (SQLException e) {
            System.out.println("Login error: " + e.getMessage());
        }

        return userData.isEmpty() ? null : userData;
    }
    
    public void bookTicket(int userId, int concertId, int quantity) {
    try {
        String checkSql = "SELECT c_availableSeats FROM tbl_concert WHERE c_id = ?";
        List<Map<String, Object>> result = fetchRecords(checkSql, concertId);

        if (result.isEmpty()) {
            System.out.println("Invalid Concert ID.");
            return;
        }

        int available = Integer.parseInt(result.get(0).get("c_availableSeats").toString());

        if (quantity > available) {
            System.out.println("Not enough seats available. Only " + available + " left.");
            return;
        }

        String insertSql = "INSERT INTO tbl_booking (u_id, c_id, b_quantity, b_status, b_date) "
                         + "VALUES (?, ?, ?, ?, datetime('now'))";
        addRecord(insertSql, userId, concertId, quantity, "Reserved");

        int newSeats = available - quantity;
        String updateSql = "UPDATE tbl_concert SET c_availableSeats = ? WHERE c_id = ?";
        updateRecord(updateSql, newSeats, concertId);

        System.out.println("Booking successful! You reserved " + quantity + " tickets.");

    } catch (Exception e) {
        System.out.println("Error while booking ticket: " + e.getMessage());
    }
}
    
    public void viewBooking() {
        String sql = "SELECT b.b_id, u.u_name, u.u_email, c.c_artist, c.c_venue, " +
                     "c.c_date, c.c_time, b.b_quantity, b.b_status, b.b_date " +
                     "FROM tbl_booking b " +
                     "JOIN tbl_user u ON b.u_id = u.u_id " +
                     "JOIN tbl_concert c ON b.c_id = c.c_id " +
                     "ORDER BY b.b_date ASC";

        try (Connection conn = this.connectDB();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            System.out.println("----------------------------------------------------------------------------------------------------------");
            System.out.printf("%-10s | %-20s | %-25s | %-20s | %-20s | %-14s | %-5s | %-10s | %-20s |\n",
                              "BookingID", "User Name", "User Email", "Artist", "Venue", "Concert Date", "Time", "Qty", "Status");
            System.out.println("----------------------------------------------------------------------------------------------------------");

            while (rs.next()) {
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

            System.out.println("----------------------------------------------------------------------------------------------------------");

        } catch (SQLException e) {
            System.out.println("Error fetching bookings: " + e.getMessage());
        }
    }

    public void viewMyBookings(int userId) {
    String sql = "SELECT b.b_id, c.c_artist, c.c_venue, c.c_date, c.c_time, b.b_quantity, b.b_status, b.b_date " +
                 "FROM tbl_booking b " +
                 "JOIN tbl_concert c ON b.c_id = c.c_id " +
                 "WHERE b.u_id = ? " +
                 "ORDER BY b.b_date DESC";

    String[] headers = {"Booking ID", "Artist", "Venue", "Date", "Time", "Quantity", "Status", "Booking Date"};
    String[] columns = {"b_id", "c_artist", "c_venue", "c_date", "c_time", "b_quantity", "b_status", "b_date"};

    try (Connection conn = this.connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, userId);

        try (ResultSet rs = pstmt.executeQuery()) {
            
            StringBuilder headerLine = new StringBuilder();
            headerLine.append("--------------------------------------------------------------------------------\n| ");
            for (String header : headers) {
                headerLine.append(String.format("%-15s | ", header));
            }
            headerLine.append("\n--------------------------------------------------------------------------------");
            System.out.println(headerLine.toString());
            
            while (rs.next()) {
                StringBuilder row = new StringBuilder("| ");
                for (String col : columns) {
                    String value = rs.getString(col);
                    row.append(String.format("%-15s | ", value != null ? value : ""));
                }
                System.out.println(row.toString());
            }
            System.out.println("--------------------------------------------------------------------------------");
        }

    } catch (SQLException e) {
        System.out.println("Error fetching bookings: " + e.getMessage());
    }
}
    
    public void viewMyConcert(int organizerId) {
    String sql = "SELECT c.c_id, c.c_artist, c.c_venue, c.c_date, c.c_time, c.c_availableSeats " +
                 "FROM tbl_concert c " +
                 "JOIN tbl_user u ON c.u_id = u.u_id " +
                 "WHERE u.u_id = ? " +
                 "ORDER BY c.c_date DESC";

    String[] headers = {"Concert ID", "Artist", "Venue", "Date", "Time", "Available Seats"};
    String[] columns = {"c_id", "c_artist", "c_venue", "c_date", "c_time", "c_availableSeats"};

    try (Connection conn = this.connectDB();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setInt(1, organizerId);

        try (ResultSet rs = pstmt.executeQuery()) {

            StringBuilder headerLine = new StringBuilder();
            headerLine.append("--------------------------------------------------------------------------------\n| ");
            for (String header : headers) {
                headerLine.append(String.format("%-15s | ", header));
            }
            headerLine.append("\n--------------------------------------------------------------------------------");
            System.out.println(headerLine.toString());

            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                StringBuilder row = new StringBuilder("| ");
                for (String col : columns) {
                    String value = rs.getString(col);
                    row.append(String.format("%-15s | ", value != null ? value : ""));
                }
                System.out.println(row.toString());
            }

            if (!hasData) {
                System.out.println("| No concerts found for your account.                                           |");
            }

            System.out.println("--------------------------------------------------------------------------------");

        }

    } catch (SQLException e) {
        System.out.println("Error fetching concerts: " + e.getMessage());
    }
}
    
}
