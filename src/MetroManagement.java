import java.sql.*;

public class MetroManagement {

    static final String URL = "jdbc:mysql://localhost:3306/metrodb";
    static final String USER = "root";
    static final String PASSWORD = "admin"; // change to your mysql password

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement stmt = con.createStatement();

            // ================= DDL TASKS =================

            // Create Stations table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Stations (" +
                "station_id INT PRIMARY KEY," +
                "station_name VARCHAR(100)," +
                "location VARCHAR(100)," +
                "platforms INT)"
            );

            // Create Metro_Trains table
            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS Metro_Trains (" +
                "train_id INT PRIMARY KEY," +
                "train_name VARCHAR(100)," +
                "capacity INT," +
                "station_id INT," +
                "FOREIGN KEY (station_id) REFERENCES Stations(station_id))"
            );

            // Add opening_year column
            stmt.executeUpdate("ALTER TABLE Stations ADD COLUMN opening_year INT");

            // Rename table
            stmt.executeUpdate("RENAME TABLE Metro_Trains TO Trains");

            System.out.println("DDL Operations Completed");


            // ================= DML TASKS =================

            // Insert stations
            stmt.executeUpdate("INSERT INTO Stations VALUES (1,'Central Station','City Center',5,2005)");
            stmt.executeUpdate("INSERT INTO Stations VALUES (2,'North Station','North Zone',3,2010)");
            stmt.executeUpdate("INSERT INTO Stations VALUES (3,'South Station','South Zone',4,2012)");
            stmt.executeUpdate("INSERT INTO Stations VALUES (4,'East Station','East Zone',2,2015)");
            stmt.executeUpdate("INSERT INTO Stations VALUES (5,'West Station','West Zone',3,2018)");

            // Insert trains
            stmt.executeUpdate("INSERT INTO Trains VALUES (101,'Metro Express',1200,1)");
            stmt.executeUpdate("INSERT INTO Trains VALUES (102,'City Rapid',1000,2)");
            stmt.executeUpdate("INSERT INTO Trains VALUES (103,'Urban Link',900,3)");

            // Update capacity
            stmt.executeUpdate("UPDATE Trains SET capacity=1100 WHERE train_id=102");

            // Delete one station
            stmt.executeUpdate("DELETE FROM Stations WHERE station_id=5");

            System.out.println("DML Operations Completed");


            // ================= DISPLAY DATA =================

            System.out.println("\nStations Table:");
            ResultSet rs1 = stmt.executeQuery("SELECT * FROM Stations");

            while(rs1.next()) {
                System.out.println(
                    rs1.getInt("station_id") + " | " +
                    rs1.getString("station_name") + " | " +
                    rs1.getString("location") + " | " +
                    rs1.getInt("platforms") + " | " +
                    rs1.getInt("opening_year")
                );
            }

            System.out.println("\nTrains Table:");
            ResultSet rs2 = stmt.executeQuery("SELECT * FROM Trains");

            while(rs2.next()) {
                System.out.println(
                    rs2.getInt("train_id") + " | " +
                    rs2.getString("train_name") + " | " +
                    rs2.getInt("capacity") + " | " +
                    rs2.getInt("station_id")
                );
            }


            // ================= DCL TASKS =================

            stmt.executeUpdate("CREATE USER 'metro_staff'@'localhost' IDENTIFIED BY '1234'");
            stmt.executeUpdate("GRANT SELECT ON metrodb.Stations TO 'metro_staff'@'localhost'");
            stmt.executeUpdate("GRANT INSERT ON metrodb.Trains TO 'metro_staff'@'localhost'");

            // revoke permission
            stmt.executeUpdate("REVOKE INSERT ON metrodb.Trains FROM 'metro_staff'@'localhost'");

            System.out.println("\nDCL Operations Completed");


            con.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}