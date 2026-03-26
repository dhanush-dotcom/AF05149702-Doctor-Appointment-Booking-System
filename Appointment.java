package com.dhanush.appointment;

public class Appointment {
    int id;
    String patient;
    int doctorId;
    String date;
    String time;

    public Appointment(int id, String patient, int doctorId, String date, String time) {
        this.id = id;
        this.patient = patient;
        this.doctorId = doctorId;
        this.date = date;
        this.time = time;
    }
}