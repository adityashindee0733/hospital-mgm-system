
package practice;

import java.sql.*;

public class Doctor {

    public static void main(String[] args) {
        displayDoctors("Cardiologist");
    }

    public static void insertDoctor() {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Doctor VALUES (?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 101);
            ps.setString(2, "Dr. Amit");
            ps.setString(3, "Cardiologist");
            ps.setString(4, "9876543210");

            ps.executeUpdate();

            System.out.println("Doctor Inserted Successfully");

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void displayDoctors(String specialization) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Doctor WHERE specialization = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, specialization);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("doctor_id") + " " +
                    rs.getString("name") + " " +
                    rs.getString("specialization") + " " +
                    rs.getString("contact")
                );
            }

            con.close();
        }
        catch (Exception e) {
            System.out.println(e);
        }
    }
}
