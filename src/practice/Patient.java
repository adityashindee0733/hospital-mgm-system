
package practice;

import java.sql.*;

public class Patient {

    public static void main(String[] args) {
        displayPatients();
    }

    public static void insertPatient(int id, String name, int age,
            String gender, String contact, String disease) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Patient VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, gender);
            ps.setString(5, contact);
            ps.setString(6, disease);

            ps.executeUpdate();

            System.out.println("Patient Inserted Successfully");
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void displayPatients() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM Patient");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("patient_id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("gender") + " " +
                    rs.getString("contact") + " " +
                    rs.getString("disease")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void searchPatient(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Patient WHERE patient_id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Patient ID: " + rs.getInt("patient_id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Gender: " + rs.getString("gender"));
                System.out.println("Contact: " + rs.getString("contact"));
                System.out.println("Disease: " + rs.getString("disease"));
            } else {
                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void displayOlderPatients() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM Patient WHERE age > ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 50);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("patient_id") + " " +
                    rs.getString("name") + " " +
                    rs.getInt("age") + " " +
                    rs.getString("disease")
                );
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void updateContact(int id, String contact) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE Patient SET contact = ? WHERE patient_id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, contact);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Contact Updated Successfully");
            } else {
                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void deletePatient(int id) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "DELETE FROM Patient WHERE patient_id = ?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Patient Deleted Successfully");
            } else {
                System.out.println("Patient Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void countPatients() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT COUNT(*) AS total FROM Patient";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("Total Patients: " + rs.getInt("total"));
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
