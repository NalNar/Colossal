// package Colossal;
import java.io.Serializable;
import java.time.LocalDateTime;
/**
 *
 * Appointment
 */
/**
 * Represents an appointment between a patient and a doctor.
 */
public class Appointment implements Serializable {
    private static int currID = 1;
    private static final long serialVersionUID = 1L;
    private int appointmentID;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime time;
    private boolean status;

    /**
     * Creates a scheduled appointment and reserves the doctor's time.
     *
     * @param patient the patient for the appointment
     * @param doctor the doctor for the appointment
     * @param time the appointment date and time
     */
    public Appointment(Patient patient, Doctor doctor, LocalDateTime time) {
        appointmentID = currID;
        currID++;
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
        status = true;
        doctor.addUnavailability(time);
    }

    /**
     * Cancels this appointment and releases the reserved time.
     */
    public void cancel() {
        if (status) {
            doctor.removeUnavailability(time);
            status = false;
        }
    }

    /**
     * Reschedules this appointment to a new date and time.
     *
     * @param newTime the new date and time
     */
    public void reschedule(LocalDateTime newTime) {
        if (!status || newTime == null || time.equals(newTime)) {
            return;
        }
        doctor.removeUnavailability(this.time);
        doctor.addUnavailability(newTime);
        this.time = newTime;
    }

    /**
     * Gets the appointment's unique ID.
     *
     * @return the appointment's unique ID
     */
    public int getAppointmentID() {
        return appointmentID;
    }

    /**
     * Gets the patient associated with this appointment.
     *
     * @return the patient associated with this appointment
     */
    public Patient getPatient() {
        return patient;
    }  

    /**
     * Gets the doctor associated with this appointment.
     *
     * @return the doctor associated with this appointment
     */
    public Doctor getDoctor() {
        return doctor;
    }  

    /**
     * Gets the appointment date and time.
     *
     * @return the appointment date and time
     */
    public LocalDateTime getTime() {
        return time;
    }  

    /**
     * Gets whether this appointment is currently scheduled.
     *
     * @return {@code true} while the appointment is scheduled
     */
    public boolean getStatus() {
        return status;
    }

    /**
     * Restores the next appointment ID after loading saved data.
     *
     * @param nextID the next ID that should be assigned
     */
    public static void setCurrID(int nextID) {
        currID = nextID;
    }
}

