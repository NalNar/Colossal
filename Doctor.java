import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;

public class Doctor implements Serializable
{
    private static int currID = 1;
    private int doctorID;
    private String name;
    private ArrayList<LocalDateTime> unavailableTimes = new ArrayList<LocalDateTime>();

    public Doctor(String name)
    {
        doctorID = currID;
        currID++;
        this.name = name;
    }

    public void addUnavailability(LocalDateTime time)
    {
        unavailableTimes.add(time);
    }

    public void removeUnavailability(LocalDateTime time)
    {
        unavailableTimes.remove(time);
    }

    public boolean isAvailable(LocalDateTime time)
    {
        return !unavailableTimes.contains(time);
    }

    public int getDoctorID() 
    {
        return doctorID;
    }

    public String getName() 
    {
        return name;
    }

    public ArrayList<LocalDateTime> getUnavailabilities() 
    {
        return unavailableTimes;
    }
    
}


