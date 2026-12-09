import java.io.Serializable;

public class Patient implements Serializable
{
    private static int currID = 1;
    private int patientID;
    private String name;

    public Patient(String name)
    {
        patientID = currID;
        currID++;
        this.name = name;
    }

    public int getPatientID() 
    {
        return patientID;
    }

    public String getName() 
    {
        return name;
    }  
}
