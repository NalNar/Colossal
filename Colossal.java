import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Command-line entry point for the hospital appointment system.
 */
public class Colossal {
    private static final File DATA_FILE = new File("hospital.dat");
    private static final DateTimeFormatter INPUT_FORMAT =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
    /**
     * Starts the interactive hospital system application.
     *
     * @param args command-line arguments; not used
     */
    public static void main(String[] args) {
        HospitalSystem system = loadSystem();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1:
                    registerPatient(scanner, system);
                    break;
                case 2:
                    manageDoctors(scanner, system);
                    break;
                case 3:
                    bookAppointment(scanner, system);
                    break;
                case 4:
                    manageAppointments(scanner, system);
                    break;
                case 5:
                    viewSchedule(scanner, system);
                    break;
                case 6:
                    viewPatientHistory(scanner, system);
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }

            if (running) {
                saveSystem(system);
                pauseAfterSave();
            }
        }

        saveSystem(system);
        scanner.close();
        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("========================================");
        System.out.println("Colossal - Hospital Appointment System");
        System.out.println("========================================");
        System.out.println("1. Register Patient");
        System.out.println("2. Manage Doctors");
        System.out.println("3. Book Appointment");
        System.out.println("4. Manage Appointments");
        System.out.println("5. View Doctor Schedule");
        System.out.println("6. View Patient Appointment History");
        System.out.println("0. Exit");
    }

    private static void registerPatient(Scanner scanner, HospitalSystem system) {
        System.out.print("Patient name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Patient name cannot be empty.");
            return;
        }

        system.registerPatient(name);
        ArrayList<Patient> patients = system.getPatients();
        Patient patient = patients.get(patients.size() - 1);
        System.out.println("Patient registered: " + patient.getPatientID()
            + " - " + patient.getName());
    }

    private static void manageDoctors(Scanner scanner, HospitalSystem system) {
        System.out.println();
        System.out.println("1. Add doctor");
        System.out.println("2. Remove doctor");
        System.out.println("3. List doctors");
        int choice = readInt(scanner, "Choose an option: ");

        if (choice == 1) {
            System.out.print("Doctor name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                System.out.println("Doctor name cannot be empty.");
                return;
            }
            system.addDoctor(name);
            ArrayList<Doctor> doctors = system.getDoctors();
            Doctor doctor = doctors.get(doctors.size() - 1);
            System.out.println("Doctor added: " + doctor.getDoctorID()
                + " - " + doctor.getName());
        }
        else if (choice == 2) {
            int doctorID = readInt(scanner, "Doctor ID: ");
            if (system.findDoctor(doctorID) == null) {
                System.out.println("Doctor not found.");
                return;
            }
            system.removeDoctor(doctorID);
            System.out.println("Doctor removed.");
        }
        else if (choice == 3) {
            listDoctors(system);
        }
        else {
            System.out.println("Invalid option.");
        }
    }

    private static void bookAppointment(Scanner scanner, HospitalSystem system) {
        listPatients(system);
        listDoctors(system);

        int patientID = readInt(scanner, "Patient ID: ");
        int doctorID = readInt(scanner, "Doctor ID: ");
        LocalDateTime time = readDateTime(scanner);
        if (time == null) {
            return;
        }

        if (system.bookAppointment(patientID, doctorID, time)) {
            System.out.println("Appointment booked successfully.");
        }
        else {
            System.out.println("Booking failed. Check IDs, date, and doctor availability.");
        }
    }

    private static void manageAppointments(Scanner scanner, HospitalSystem system) {
        listAppointments(system);
        System.out.println("1. Cancel appointment");
        System.out.println("2. Reschedule appointment");
        int choice = readInt(scanner, "Choose an option: ");

        int appointmentID = readInt(scanner, "Appointment ID: ");
        Appointment appointment = system.findAppointment(appointmentID);
        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }

        if (choice == 1) {
            system.cancelAppointment(appointmentID);
            if (!appointment.getStatus()) {
                System.out.println("Appointment canceled.");
            }
            else {
                System.out.println("Unable to cancel appointment.");
            }
        }
        else if (choice == 2) {
            LocalDateTime time = readDateTime(scanner);
            if (time != null && system.rescheduleAppointment(appointmentID, time)) {
                System.out.println("Appointment rescheduled.");
            }
            else {
                System.out.println("Rescheduling failed. The time may be unavailable or the appointment canceled.");
            }
        }
        else {
            System.out.println("Invalid option.");
        }
    }

    private static void viewSchedule(Scanner scanner, HospitalSystem system) {
        listDoctors(system);
        int doctorID = readInt(scanner, "Doctor ID: ");
        if (system.findDoctor(doctorID) == null) {
            System.out.println("Doctor not found.");
            return;
        }
        printAppointments(system.doctorSchedule(doctorID));
    }

    private static void viewPatientHistory(Scanner scanner, HospitalSystem system) {
        listPatients(system);
        int patientID = readInt(scanner, "Patient ID: ");
        if (system.findPatient(patientID) == null) {
            System.out.println("Patient not found.");
            return;
        }
        printAppointments(system.patientHistory(patientID));
    }

    private static void listPatients(HospitalSystem system) {
        System.out.println("\nPatients:");
        if (system.getPatients().isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Patient patient : system.getPatients()) {
            System.out.println(patient.getPatientID() + " - " + patient.getName());
        }
    }

    private static void listDoctors(HospitalSystem system) {
        System.out.println("\nDoctors:");
        if (system.getDoctors().isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Doctor doctor : system.getDoctors()) {
            System.out.println(doctor.getDoctorID() + " - " + doctor.getName());
        }
    }

    private static void listAppointments(HospitalSystem system) {
        System.out.println("\nAppointments:");
        printAppointments(system.getAppointments());
    }

    private static void printAppointments(ArrayList<Appointment> appointments) {
        if (appointments.isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (Appointment appointment : appointments) {
            String status = appointment.getStatus() ? "Scheduled" : "Canceled";
            System.out.println(appointment.getAppointmentID() + " - "
                + appointment.getTime().format(INPUT_FORMAT)
                + " - " + appointment.getPatient().getName()
                + " with " + appointment.getDoctor().getName()
                + " [" + status + "]");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            }
            catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static LocalDateTime readDateTime(Scanner scanner) {
        System.out.print("Appointment date/time (yyyy-MM-dd HH:mm): ");
        String input = scanner.nextLine().trim();
        try {
            return LocalDateTime.parse(input, INPUT_FORMAT);
        }
        catch (DateTimeParseException exception) {
            System.out.println("Invalid date/time.");
            return null;
        }
    }

    private static HospitalSystem loadSystem() {
        if (!DATA_FILE.exists()) {
            return new HospitalSystem();
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            HospitalSystem system = (HospitalSystem) input.readObject();
            system.restoreNextIds();
            return system;
        }
        catch (Exception exception) {
            System.out.println("Could not load saved data. Starting with an empty system.");
            return new HospitalSystem();
        }
    }

    private static void saveSystem(HospitalSystem system) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            output.writeObject(system);
        }
        catch (Exception exception) {
            System.out.println("Could not save data: " + exception.getMessage());
        }
    }

    private static void pauseAfterSave() {
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException exception){
            Thread.currentThread().interrupt();
        }
    }
}
