import java.io.Serializable;

/**
 * Represents a patient registered in the hospital system.
 */
public class Patient implements Serializable {
    private static int currID = 1;
    private static final long serialVersionUID = 1L;
    private int patientID;
    private String name;

    /**
     * Creates a patient and assigns its unique patient ID.
     *
     * @param name the patient's name
     */
    public Patient(String name) {
        patientID = currID;
        currID++;
        this.name = name;
    }

    /**
     * Gets the patient's unique ID.
     *
     * @return the patient's unique ID
     */
    public int getPatientID() {
        return patientID;
    }

    /**
     * Gets the patient's name.
     *
     * @return the patient's name
     */
    public String getName() {
        return name;
    }  

    /**
     * Restores the next patient ID after loading saved data.
     *
     * @param nextID the next ID that should be assigned
     */
    public static void setCurrID(int nextID) {
        currID = nextID;
    }
}
