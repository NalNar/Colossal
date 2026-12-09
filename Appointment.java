import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable
{
    private static int currID = 1;
    private int appointmentID;
    private Patient patient;
    private Doctor doctor;
    private LocalDateTime time;
    private boolean status;

    public Appointment(Patient patient, Doctor doctor, LocalDateTime time)
    {
        appointmentID = currID;
        currID++;
        this.patient = patient;
        this.doctor = doctor;
        this.time = time;
        status = true;
        doctor.addUnavailability(time);
    }

    public void cancel()
    {
        doctor.removeUnavailability(time);
        status = false;
    }

    public void reschedule(LocalDateTime newTime)
    {
        doctor.removeUnavailability(this.time);
        doctor.addUnavailability(newTime);
        this.time = newTime;
    }

    public int getAppointmentID() 
    {
        return appointmentID;
    }

    public Patient getPatient() 
    {
        return patient;
    }  

    public Doctor getDoctor() 
    {
        return doctor;
    }  

    public LocalDateTime getTime() 
    {
        return time;
    }  

    public boolean getStatus()
    {
        return status;
    }
}

