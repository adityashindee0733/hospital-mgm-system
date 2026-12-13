
package practice;

import java.sql.*;

public class Appointment {

    public static void main(String[] args) {
        insertAppointment();
        displayAppointments();
        countPatients();
        countAppointments();
    
    }

    public static void insertAppointment() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO Appointment (patient_id, doctor_id, appointment_date) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);
            ps.setInt(2, 101);
            ps.setDate(3, Date.valueOf("2026-12-07"));

            ps.executeUpdate();

            System.out.println("Appointment Booked Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    

public static void displayAppointments() {

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT Patient.name AS patient_name, Doctor.name AS doctor_name, Appointment.appointment_date " +
                       "FROM Appointment " +
                       "INNER JOIN Patient ON Appointment.patient_id = Patient.patient_id " +
                       "INNER JOIN Doctor ON Appointment.doctor_id = Doctor.doctor_id";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                "Patient: " + rs.getString("patient_name") +
                " | Doctor: " + rs.getString("doctor_name") +
                " | Date: " + rs.getDate("appointment_date")
            );
        }

        con.close();
    }
    catch (Exception e) {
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
    }
    catch (Exception e) {
        System.out.println(e);
    }
}

public static void countAppointments() {

    try {
        Connection con = DBConnection.getConnection();

        String query = "SELECT Doctor.name, COUNT(Appointment.appointment_id) AS total " +
                       "FROM Doctor " +
                       "LEFT JOIN Appointment ON Doctor.doctor_id = Appointment.doctor_id " +
                       "GROUP BY Doctor.doctor_id, Doctor.name";

        PreparedStatement ps = con.prepareStatement(query);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println(
                rs.getString("name") +
                " - Total Appointments: " +
                rs.getInt("total")
            );
        }

        con.close();
    }
    catch (Exception e) {
        System.out.println(e);
    }
}

}
