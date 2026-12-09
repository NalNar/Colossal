import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
/**
 *
 * Doctor
 */
/**
 * Represents a doctor and the times at which they are unavailable.
 */
public class Doctor implements Serializable {
    private static int currID = 1;
    private static final long serialVersionUID = 1L;
    private int doctorID;
    private String name;
    private ArrayList<LocalDateTime> unavailableTimes = new ArrayList<LocalDateTime>();

    /**
     * Creates a doctor and assigns a unique doctor ID.
     *
     * @param name the doctor's name
     */
    public Doctor(String name) {
        doctorID = currID;
        currID++;
        this.name = name;
    }

    /**
     * Marks a time as unavailable for this doctor.
     *
     * @param time the unavailable date and time
     */
    public void addUnavailability(LocalDateTime time) {
        unavailableTimes.add(time);
    }

    /**
     * Removes an unavailable time when an appointment is canceled or changed.
     *
     * @param time the date and time to make available
     */
    public void removeUnavailability(LocalDateTime time) {
        unavailableTimes.remove(time);
    }

    /**
     * Checks whether this doctor has no appointment at the given time.
     *
     * @param time the date and time to check
     * @return {@code true} when the time is available
     */
    public boolean isAvailable(LocalDateTime time) {
        return !unavailableTimes.contains(time);
    }

    /**
     * Gets the doctor's unique ID.
     *
     * @return the doctor's unique ID
     */
    public int getDoctorID() {
        return doctorID;
    }

    /**
     * Gets the doctor's name.
     *
     * @return the doctor's name
     */
    public String getName() {
        return name;
    }

    /**
     * Gets the times for which this doctor is unavailable.
     *
     * @return a list of unavailable dates and times
     */
    public ArrayList<LocalDateTime> getUnavailabilities() {
        return unavailableTimes;
    }

    /**
     * Restores the next doctor ID after loading saved data.
     *
     * @param nextID the next ID that should be assigned
     */
    public static void setCurrID(int nextID) {
        currID = nextID;
    }
    
}


