import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

public class HospitalSystem implements Serializable
{
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Appointment> appointments;

    public HospitalSystem()
    {
    }

    public void registerPatient(String name)
    {
        Patient patient = new Patient(name);
        patients.add(patient);
    }

    public void addDoctor(String name)
    {
        Doctor doctor = new Doctor(name);
        doctors.add(doctor);
    }

    public void removeDoctor(int doctorID)
    {
        int size = doctors.size();
        for (int i = 0; i < size; i++)
        {
            if (doctors.get(i).getDoctorID() == doctorID)
            {
                doctors.remove(i);
                break;
            }
        }
    }

    public boolean bookAppointment(int patientID, int doctorID, LocalDateTime time)
    {
        Patient patient = null;
        int size = patients.size();
        for (int i = 0; i < size; i++)
        {
            if (patients.get(i).getPatientID() == patientID)
            {
                patient = patients.get(i);
                break;
            }
        }
        if (patient == null)
        {
            return false;
        }

        Doctor doctor = null;
        size = doctors.size();
        for (int i = 0; i < size; i++)
        {
            if (doctors.get(i).getDoctorID() == doctorID)
            {
                doctor = doctors.get(i);
                break;
            }
        }
        if (doctor == null)
        {
            return false;
        }

        if (doctor.isAvailable(time))
        {
            Appointment appointment = new Appointment(patient, doctor, time);
            appointments.add(appointment);
            return true;
        }
        else
        {
            return false;
        }
    }

    public void cancelAppointment(int appointmentID)
    {
        int size = appointments.size();
        for (int i = 0; i < size; i++)
        {
            if (appointments.get(i).getAppointmentID() == appointmentID)
            {
                appointments.get(i).cancel();
                break;
            }
        }
    }
   
    public boolean rescheduleAppointment(int appointmentID, LocalDateTime time)
    {
        int size = appointments.size();
        for (int i = 0; i < size; i++)
        {
            if (appointments.get(i).getAppointmentID() == appointmentID && appointments.get(i).getDoctor().isAvailable(time))
            {
                appointments.get(i).reschedule(time);
                return true;
            }
        }
        return false;
    }

    public ArrayList<Appointment> doctorSchedule(int doctorID)
    {
        ArrayList<Appointment> docAppointments = new ArrayList<Appointment>();
        int size = appointments.size();
        for (int i = 0; i < size; i++)
        {
            if (appointments.get(i).getDoctor().getDoctorID() == doctorID)
            {
                docAppointments.add(appointments.get(i));
            }
        }
        return docAppointments;
    }

    public ArrayList<Appointment> patientHistory(int patientID)
    {
        ArrayList<Appointment> patientAppointments = new ArrayList<Appointment>();
        int size = appointments.size();
        for (int i = 0; i < size; i++)
        {
            if (appointments.get(i).getPatient().getPatientID() == patientID)
            {
                patientAppointments.add(appointments.get(i));
            }
        }
        return patientAppointments;
    }
}
