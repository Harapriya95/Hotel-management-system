package hotel.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conn {
    Connection c;
    Statement s;

    public Conn() { // Explicitly public constructor
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to the database
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hotelmanagementsystem", 
                "root", 
                "r#1995@priya"
            );

            // Create a statement
            s = c.createStatement();
        } catch (ClassNotFoundException | SQLException e) {
            // Print stack trace for debugging

        }
    }
}

