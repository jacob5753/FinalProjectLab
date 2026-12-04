
/**
 * Shows a citizen of Lonney Tunes
 *
 * @author Jacob Patterson jpatterson@student.sdccd.edu
 * @version 1.0
 * @since 12/3/26
 */
public class Citizen
{
    private String firstName;
    private String lastName;
    /**
     * Creates a citizen with default names.
     */
    public Citizen()
    {
        firstName = "No Name";
        lastName = "No Name";
    }
    /**
     * creates a citizen with the given names
     * @param inFirst the first name
     * @param inLast the last name
     */
    public Citizen(String inFirst, String inLast)
    {
        firstName = inFirst;
        lastName = inLast;
    }
    /**
     * sets the first name
     * @param inFirst the first name
     */
    public void setFirstName(String inFirst)
    {
        firstName = inFirst;
    }
    /**
     * returns the first name
     * @return firstName
     */
    public String getFirstName()
    {
        return firstName;
    }
    /**
     * sets the last name
     * @param inLast the last name
     */
    public void setLastName(String inLast)
    {
        lastName = inLast;
    }
    /**
     * returns the last name
     * @return lastName
     */
    public String getLastName()
    {
        return lastName;
    }
    /**
     * returns the citizens full name
     * @return first and last name
     */
    public String toString()
    {
        return firstName + " " + lastName;
    }
}