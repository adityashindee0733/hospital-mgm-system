package practice;


import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hospital",
                "root",
                "Aditya@22"
            );

            System.out.println("MySQL Connected Successfully");
        }
        catch (Exception e) {
            System.out.println(e);
        }

        return con;
    }
}
