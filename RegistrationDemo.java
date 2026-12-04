import java.io.*;
/**
 * Runs Looney Tunes car registration program
 *
 * @author Jacob Patterson jpatterson@student.sdccd.edu
 * @version 1.0
 * @since 12/4/26
 */
public class RegistrationDemo
{
    /**
     * reads registration information and creates a report
     * @param args command line arguments
     * @throws IOException if a file error occurs
     */
    public static void main(String[] args) throws IOException
    {
        RegistrationMethods dmv = new RegistrationMethods();
        dmv.setFileNames();
        int size = dmv.getArraySize();
        CarOwner[] ltState = new CarOwner[size];
        dmv.processTextToArray(ltState);
        dmv.printArrayToFile("List of Car Owners", ltState);
        CarOwner[] overdue = dmv.flagOverdueOwners(ltState);
        dmv.printArrayToFile(
            "Owners with expired registration", overdue);
        CarOwner[] almostDue = dmv.flagAlmostDueOwners(ltState);
        dmv.printArrayToFile(
            "Owners with registration expiring in 3 months or less",
            almostDue);
        System.out.println("The output file can be found at: "
        + dmv.getOutputFileName());
    }
}