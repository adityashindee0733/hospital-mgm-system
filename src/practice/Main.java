
package practice;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display All Patients");
            System.out.println("2. Search Patient");
            System.out.println("3. Display Patients Age > 50");
            System.out.println("4. Update Patient Contact");
            System.out.println("5. Delete Patient");
            System.out.println("6. Display Doctors");
            System.out.println("7. Display Doctors by Specialization");
            System.out.println("8. Book Appointment");
            System.out.println("9. Display Patient and Doctor Names");
            System.out.println("10. Count Total Patients");
            System.out.println("11. Count Appointments by Doctor");
            System.out.println("0. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Patient.displayPatients();
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    Patient.searchPatient(sc.nextInt());
                    break;

                case 3:
                    Patient.displayOlderPatients();
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter New Contact: ");
                    String contact = sc.next();

                    Patient.updateContact(id, contact);
                    break;

                case 5:
                    System.out.print("Enter Patient ID: ");
                    Patient.deletePatient(sc.nextInt());
                    break;

                case 6:
                    Doctor.displayDoctors("Cardiologist");
                    break;

                case 7:
                    System.out.print("Enter Specialization: ");
                    String specialization = sc.next();

                    Doctor.displayDoctors(specialization);
                    break;

                case 8:
                    Appointment.insertAppointment();
                    break;

                case 9:
                    Appointment.displayAppointments();
                    break;

                case 10:
                    Patient.countPatients();
                    break;

                case 11:
                    Appointment.countAppointments();
                    break;

                case 0:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 0);

        sc.close();
    }
}
