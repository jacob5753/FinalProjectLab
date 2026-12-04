import java.util.Scanner;
import java.util.Arrays;
import java.io.*;
/**
 * Looks at car registration info and creates a report of expired and almost due registrations
 *
 * @author Jacob Patterson jpatterson@student.sdccd.edu
 * @version 1.0
 * @since 12/3/26
 */
public class RegistrationMethods
{
    private String inputFileName;
    private String outputFileName;
    private static final int REG_MONTH = 4;
    private static final int REG_YEAR = 2025;
    /**
     * asks the user for the input and output file paths
     */
    public void setFileNames()
    {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the path to the registrations.csv file (ie c:/tmp/registration.csv): ");
        inputFileName = keyboard.nextLine();
        File inputFile = new File(inputFileName);
        while (!inputFile.exists())
        {
            System.out.print("File not found. Enter the path again: ");
            inputFileName = keyboard.nextLine();
            inputFile = new File(inputFileName);
        }
        System.out.print("Enter the path where output.txt should be saved (ie c:/tmp/output.txt): ");
        outputFileName = keyboard.nextLine();
    }
    /**
     * counts the number of car owners in the input file
     * @return the number of car owners
     * @throws IOException if the file cannot be read
     */
    public int getArraySize() throws IOException
    {
        File inputFile = new File(inputFileName);
        Scanner input = new Scanner(inputFile);
        int count = 0;
        input.nextLine();
        while (input.hasNextLine())
        {
            input.nextLine();
            count++;
        }
        input.close();
        return count;
    }
    /**
     * reads the csv file and fills the car owner array
     * @param inArray the array of car owners
     * @throws IOException if the file cannot be read
     */
    public void processTextToArray(CarOwner[] inArray)
        throws IOException
    {
        File inputFile = new File(inputFileName);
        Scanner input = new Scanner(inputFile);
        input.nextLine();
        int element = 0;
        while (input.hasNextLine())
        {
            String line = input.nextLine();
            String[] data = line.split(",");
            String firstName = data[1];
            String lastName = data[0];
            String license = data[2];
            
            int month = Integer.parseInt(data[3]);
            int year = Integer.parseInt(data[4]);
            inArray[element] = new CarOwner(firstName,
            lastName, license, month, year);
            element++;
        }
        input.close();
    }
    /**
     * prints a heading and an array to the output file
     * @param inMsg the heading
     * @param inArray the array of car owners
     * @throws IOException if the file cannot be written
     */
    public void printArrayToFile(String inMsg,
        CarOwner[] inArray) throws IOException
    {
        FileWriter fw = new FileWriter(outputFileName, true);
        PrintWriter output = new PrintWriter(fw);
        output.println(inMsg);
        for (int i = 0; i < inArray.length; i++)
        {
            output.println(inArray[i]);
        }
        output.println();
        output.close();
    }
    /**
     * Finds owners whose registrations are expired
     * @param inArray the array of all car owners
     * @return an array of owners with expired registration
     */
    public CarOwner[] flagOverdueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int count = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12
             + inArray[i].getMonth();
            int difference = monthsTotal - ownerMonths;
            if (difference > 12)
            {
                count++;
            }
        }
        CarOwner[] overdue = new CarOwner[count];
        int index = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12
            + inArray[i].getMonth();
            int difference = monthsTotal - ownerMonths;
            if (difference > 12)
            {
                overdue[index] = inArray[i];
                index++;
            }
        }
        return overdue;
    }
    /**
     * finds owners whose registrations are almost due
     * @param inArray the array of all car owners
     * @return an array of owners with almost due registration
     */
    public CarOwner[] flagAlmostDueOwners(CarOwner[] inArray)
    {
        int monthsTotal = REG_YEAR * 12 + REG_MONTH;
        int count = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12
                + inArray[i].getMonth();
            int difference = monthsTotal - ownerMonths;
            if (difference > 9 && difference <= 12)
            {
                count++;
            }
        }
        CarOwner[] almostDue = new CarOwner[count];
        int index = 0;
        for (int i = 0; i < inArray.length; i++)
        {
            int ownerMonths = inArray[i].getYear() * 12
                + inArray[i].getMonth();
            int difference = monthsTotal - ownerMonths;
            if (difference > 9 && difference <= 12)
            {
                almostDue[index] = inArray[i];
                index++;
            }
        }
        return almostDue;
    }
    /**
     * returns the location of the output file
     * @return the output file name and path
     */
    public String getOutputFileName()
    {
        return outputFileName;
    }
}