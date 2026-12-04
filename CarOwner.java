
/**
 * Represents a citizen who owns a car
 *
 * @author Jacob Patterson jpatterson@student.sdccd.edu
 * @version 1.0
 * @since 12/3/26
 */
public class CarOwner extends Citizen
{
    private String license;
    private int month;
    private int year;
    /**
     * creates a car owner with default values
     */
    public CarOwner()
    {
        super();
        license = "Not Assigned";
        month = 0;
        year = 0;
    }
    /**
     * creates a car owner with the given information
     * @param inFirst the first name
     * @param inLast the last name
     * @param inLicense the license plate
     * @param inMonth the registration month
     * @param inYear the registration year
     */
    public CarOwner(String inFirst, String inLast,
                    String inLicense, int inMonth, int inYear)
    {
        super(inFirst, inLast);
        license = inLicense;
        month = inMonth;
        year = inYear;
    }
    /**
     * sets the license plate
     * @param inLicense the license plate
     */
    public void setLicense(String inLicense)
    {
        license = inLicense;
    }
    /**
     * Returns the license plate
     * @return license
     */
    public String getLicense()
    {
        return license;
    }
    /**
     * Sets the registration month.
     * @param inMonth the registration month
     */
    public void setmonth(int inMonth)
    {
        month = inMonth;
    }
    /**
     * Returns the registration month
     * @return month
     */
    public int getMonth()
    {
        return month;
    }
    /**
     * sets the registration year
     * @param inYear the registration year
     */
    public void setYear(int inYear)
    {
        year = inYear;
    }
    /**
     * returns the registration year
     * @return year
     */
    public int getYear()
    {
        return year;
    }
    /**
     * returns the car ownerss registration information
     * @return name, license, month and year
     */
    public String toString()
    {
        return super.toString() + "\t\t" + license
               + "\t\t" + month + "/" + year;
    }
}