import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
/**
 *
 * HospitalSystem
 */

<<<<<<< HEAD
public class HospitalSystem implements Serializable
{
    private static final String DATA_FILE = "hospital_system.dat";

=======
/**
 * Stores patients, doctors, and appointments and manages hospital operations.
 */
public class HospitalSystem implements Serializable{
    private static final long serialVersionUID = 1L;
>>>>>>> 87d1a1b (added interactivity and CLI based)
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

<<<<<<< HEAD
    public HospitalSystem()
    {
        patients = new ArrayList<Patient>();
        doctors = new ArrayList<Doctor>();
        appointments = new ArrayList<Appointment>();
        loadData();
    }

    public void saveData()
    {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(DATA_FILE)))
        {
            output.writeObject(this);
        }
        catch (IOException exception)
        {
            System.err.println("Unable to save hospital data: " + exception.getMessage());
        }
    }

    public void loadData()
    {
        File file = new File(DATA_FILE);
        if (!file.exists())
        {
            return;
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file)))
        {
            HospitalSystem savedSystem = (HospitalSystem) input.readObject();
            patients = savedSystem.patients;
            doctors = savedSystem.doctors;
            appointments = savedSystem.appointments;
        }
        catch (IOException | ClassNotFoundException exception)
        {
            System.err.println("Unable to load hospital data: " + exception.getMessage());
        }
=======
    /**
     * Creates an empty hospital system.
     */
    public HospitalSystem() {
        patients = new ArrayList<Patient>();
        doctors = new ArrayList<Doctor>();
        appointments = new ArrayList<Appointment>();
>>>>>>> 87d1a1b (added interactivity and CLI based)
    }

    /**
     * Registers a patient when a name is provided.
     *
     * @param name the patient's name
     */
    public void registerPatient(String name) {
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        Patient patient = new Patient(name);
        patients.add(patient);
    }

    /**
     * Adds a doctor when a name is provided.
     *
     * @param name the doctor's name
     */
    public void addDoctor(String name) {
        if (name == null || name.trim().isEmpty()) {
            return;
        }
        Doctor doctor = new Doctor(name);
        doctors.add(doctor);
    }

    /**
     * Removes a doctor and appointments associated with that doctor.
     *
     * @param doctorID the doctor's unique ID
     */
    public void removeDoctor(int doctorID) {
        int size = doctors.size();
        for (int i = 0; i < size; i++) {
            if (doctors.get(i).getDoctorID() == doctorID) {
                doctors.remove(i);
                for (int j = appointments.size() - 1; j >= 0; j--) {
                    if (appointments.get(j).getDoctor().getDoctorID() == doctorID) {
                        appointments.remove(j);
                    }
                }
                break;
            }
        }
    }

    /**
     * Attempts to book an appointment.
     *
     * @param patientID the patient ID
     * @param doctorID the doctor ID
     * @param time the requested date and time
     * @return {@code true} if the appointment was booked
     */
    public boolean bookAppointment(int patientID, int doctorID, LocalDateTime time) {
        if (time == null) {
            return false;
        }
        Patient patient = null;
        int size = patients.size();
        for (int i = 0; i < size; i++) {
            if (patients.get(i).getPatientID() == patientID) {
                patient = patients.get(i);
                break;
            }
        }
        if (patient == null) {
            return false;
        }

        Doctor doctor = null;
        size = doctors.size();
        for (int i = 0; i < size; i++) {
            if (doctors.get(i).getDoctorID() == doctorID) {
                doctor = doctors.get(i);
                break;
            }
        }
        if (doctor == null) {
            return false;
        }

        if (doctor.isAvailable(time)) {
            Appointment appointment = new Appointment(patient, doctor, time);
            appointments.add(appointment);
            return true;
        }
        else {
            return false;
        }
    }

    /**
     * Cancels an appointment by ID.
     *
     * @param appointmentID the appointment ID
     */
    public void cancelAppointment(int appointmentID) {
        int size = appointments.size();
        for (int i = 0; i < size; i++) {
            if (appointments.get(i).getAppointmentID() == appointmentID) {
                appointments.get(i).cancel();
                break;
            }
        }
    }
   
    /**
     * Reschedules an active appointment if the new time is available.
     *
     * @param appointmentID the appointment ID
     * @param time the new date and time
     * @return {@code true} if rescheduling succeeded
     */
    public boolean rescheduleAppointment(int appointmentID, LocalDateTime time) {
        if (time == null) {
            return false;
        }
        int size = appointments.size();
        for (int i = 0; i < size; i++) {
            Appointment appointment = appointments.get(i);
            if (appointment.getAppointmentID() == appointmentID && appointment.getStatus()) {
                Doctor doctor = appointment.getDoctor();
                if (!appointment.getTime().equals(time) && !doctor.isAvailable(time)) {
                    return false;
                }
                appointment.reschedule(time);
                return true;
            }
        }
        return false;
    }

    /**
     * Gets a doctor's complete appointment list.
     *
     * @param doctorID the doctor ID
     * @return appointments belonging to the doctor
     */
    public ArrayList<Appointment> doctorSchedule(int doctorID) {
        ArrayList<Appointment> docAppointments = new ArrayList<Appointment>();
        int size = appointments.size();
        for (int i = 0; i < size; i++) {
            if (appointments.get(i).getDoctor().getDoctorID() == doctorID) {
                docAppointments.add(appointments.get(i));
            }
        }
        return docAppointments;
    }

    /**
     * Gets a patient's appointment history.
     *
     * @param patientID the patient ID
     * @return all appointments in the patient's history
     */
    public ArrayList<Appointment> patientHistory(int patientID) {
        ArrayList<Appointment> patientAppointments = new ArrayList<Appointment>();
        int size = appointments.size();
        for (int i = 0; i < size; i++) {
            if (appointments.get(i).getPatient().getPatientID() == patientID) {
                patientAppointments.add(appointments.get(i));
            }
        }
        return patientAppointments;
    }

    /**
     * Gets all registered patients.
     *
     * @return all registered patients
     */
    public ArrayList<Patient> getPatients() {
        return new ArrayList<Patient>(patients);
    }

    /**
     * Gets all registered doctors.
     *
     * @return all registered doctors
     */
    public ArrayList<Doctor> getDoctors() {
        return new ArrayList<Doctor>(doctors);
    }

    /**
     * Gets all appointments.
     *
     * @return all appointments
     */
    public ArrayList<Appointment> getAppointments() {
        return new ArrayList<Appointment>(appointments);
    }

    /**
     * Finds a patient by ID.
     *
     * @param patientID the patient ID
     * @return the matching patient, or {@code null}
     */
    public Patient findPatient(int patientID) {
        for (Patient patient : patients) {
            if (patient.getPatientID() == patientID) {
                return patient;
            }
        }
        return null;
    }

    /**
     * Finds a doctor by ID.
     *
     * @param doctorID the doctor ID
     * @return the matching doctor, or {@code null}
     */
    public Doctor findDoctor(int doctorID) {
        for (Doctor doctor : doctors) {
            if (doctor.getDoctorID() == doctorID) {
                return doctor;
            }
        }
        return null;
    }

    /**
     * Finds an appointment by ID.
     *
     * @param appointmentID the appointment ID
     * @return the matching appointment, or {@code null}
     */
    public Appointment findAppointment(int appointmentID) {
        for (Appointment appointment : appointments) {
            if (appointment.getAppointmentID() == appointmentID) {
                return appointment;
            }
        }
        return null;
    }

    /**
     * Updates all static ID counters after deserialization.
     */
    public void restoreNextIds() {
        int nextPatientID = 1;
        for (Patient patient : patients) {
            nextPatientID = Math.max(nextPatientID, patient.getPatientID() + 1);
        }
        Patient.setCurrID(nextPatientID);

        int nextDoctorID = 1;
        for (Doctor doctor : doctors) {
            nextDoctorID = Math.max(nextDoctorID, doctor.getDoctorID() + 1);
        }
        Doctor.setCurrID(nextDoctorID);

        int nextAppointmentID = 1;
        for (Appointment appointment : appointments) {
            nextAppointmentID = Math.max(nextAppointmentID, appointment.getAppointmentID() + 1);
        }
        Appointment.setCurrID(nextAppointmentID);
    }
}
