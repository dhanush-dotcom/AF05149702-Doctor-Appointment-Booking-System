package com.dhanush.appointment;
import java.sql.*;

public class AppointmentDAO {

    // ADD DOCTOR
    public void addDoctor(Doctor d) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO doctors(name, specialization, available_time) VALUES (?, ?, ?)"
            );

            ps.setString(1, d.name);
            ps.setString(2, d.specialization);
            ps.setString(3, d.time);

            ps.executeUpdate();
            System.out.println("Doctor Added ✅");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW DOCTORS
    public void viewDoctors() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM doctors");

            System.out.println("\nID | Name | Specialization | Time");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("doctor_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("specialization") + " | " +
                    rs.getString("available_time")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // BOOK APPOINTMENT (with double booking check 🔥)
    public void bookAppointment(Appointment a) {
        try {
            Connection con = DBConnection.getConnection();

            // CHECK SLOT
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM appointments WHERE doctor_id=? AND appointment_date=? AND time_slot=?"
            );
            check.setInt(1, a.doctorId);
            check.setString(2, a.date);
            check.setString(3, a.time);

            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                System.out.println("❌ Slot already booked!");
                return;
            }

            // INSERT
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO appointments(patient_name, doctor_id, appointment_date, time_slot) VALUES (?, ?, ?, ?)"
            );

            ps.setString(1, a.patient);
            ps.setInt(2, a.doctorId);
            ps.setString(3, a.date);
            ps.setString(4, a.time);

            ps.executeUpdate();
            System.out.println("Appointment Booked ✅");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW APPOINTMENTS (JOIN 🔥)
    public void viewAppointments() {
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(
                "SELECT a.appointment_id, a.patient_name, d.name, a.appointment_date, a.time_slot " +
                "FROM appointments a JOIN doctors d ON a.doctor_id = d.doctor_id"
            );

            System.out.println("\nID | Patient | Doctor | Date | Time");

            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " | " +
                    rs.getString(2) + " | " +
                    rs.getString(3) + " | " +
                    rs.getString(4) + " | " +
                    rs.getString(5)
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // CANCEL APPOINTMENT
    public void cancelAppointment(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM appointments WHERE appointment_id=?"
            );

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Appointment Cancelled ❌");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}