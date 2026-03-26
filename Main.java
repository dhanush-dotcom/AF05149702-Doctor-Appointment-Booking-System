package com.dhanush.appointment;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        AppointmentDAO dao = new AppointmentDAO();

        while (true) {
            System.out.println("\n===== Doctor Appointment System =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. View Doctors");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Appointments");
            System.out.println("5. Cancel Appointment");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Specialization: ");
                    String spec = sc.next();
                    System.out.print("Available Time: ");
                    String time = sc.next();

                    dao.addDoctor(new Doctor(0, name, spec, time));
                    break;

                case 2:
                    dao.viewDoctors();
                    break;

                case 3:
                    dao.viewDoctors();
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();
                    System.out.print("Patient Name: ");
                    String patient = sc.next();
                    System.out.print("Date (YYYY-MM-DD): ");
                    String date = sc.next();
                    System.out.print("Time Slot: ");
                    String t = sc.next();

                    dao.bookAppointment(new Appointment(0, patient, did, date, t));
                    break;

                case 4:
                    dao.viewAppointments();
                    break;

                case 5:
                    System.out.print("Enter Appointment ID: ");
                    int id = sc.nextInt();
                    dao.cancelAppointment(id);
                    break;

                case 6:
                    System.out.println("Exit...");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}