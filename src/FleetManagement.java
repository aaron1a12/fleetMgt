import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

//=============================================================================
/**
 * Manages the Coconut Grove Sailing Club fleet of boats, loading initial data
 * from a CSV file or serialized database, supporting menu operations, and
 * saving changes back to FleetData.db upon exit.
 *
 * @author Student
 * @version 1.0
 */
public class FleetManagement {
    //-----------------------------------------------------------------------------
    private static final Scanner keyboard = new Scanner(System.in);

    private static final String DATABASE_FILE_NAME = "FleetData.db";
    private static final int FIELD_TYPE = 0;
    private static final int FIELD_NAME = 1;
    private static final int FIELD_YEAR = 2;
    private static final int FIELD_MAKE = 3;
    private static final int FIELD_LENGTH = 4;
    private static final int FIELD_PRICE = 5;
//-----------------------------------------------------------------------------
    /**
     * Parses a single comma-separated line of boat data into a Boat object.
     *
     * @param csvLine A line formatted as TYPE,Name,Year,MakeModel,Length,Price.
     * @return A newly constructed Boat instance.
     */
    private static Boat parseBoatCsvLine(String csvLine) {

        String[] fields;
        BoatType boatType;
        String boatName;
        int manufactureYear;
        String makeModel;
        int lengthInFeet;
        double purchasePrice;

        fields = csvLine.split(",");
        boatType = BoatType.valueOf(fields[FIELD_TYPE].trim().toUpperCase());
        boatName = fields[FIELD_NAME].trim();
        manufactureYear = Integer.parseInt(fields[FIELD_YEAR].trim());
        makeModel = fields[FIELD_MAKE].trim();
        lengthInFeet = Integer.parseInt(fields[FIELD_LENGTH].trim());
        purchasePrice = Double.parseDouble(fields[FIELD_PRICE].trim());

        return new Boat(boatType, boatName, manufactureYear, makeModel,
                lengthInFeet, purchasePrice);

    } // end of parseBoatCsvLine method
//-----------------------------------------------------------------------------
    /**
     * Loads boat records from a comma-separated values text file.
     *
     * @param csvFileName The path to the CSV file.
     * @return An ArrayList of Boat objects read from the file.
     */
    private static ArrayList<Boat> loadFromCsv(String csvFileName) {

        ArrayList<Boat> fleet;
        BufferedReader reader;
        String currentLine;

        fleet = new ArrayList<Boat>();
        reader = null;

        try {
            reader = new BufferedReader(new FileReader(csvFileName));
            currentLine = reader.readLine();

            while (currentLine != null) {
                if (!currentLine.trim().isEmpty()) {
                    fleet.add(parseBoatCsvLine(currentLine));
                }
                currentLine = reader.readLine();
            }
        } catch (IOException ioException) {
            System.out.println("Error reading CSV file: " + ioException.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException closeException) {
                    System.out.println("Error closing CSV file: "
                            + closeException.getMessage());
                }
            }
        }

        return fleet;

    } // end of loadFromCsv method
//-----------------------------------------------------------------------------
    /**
     * Loads a serialized ArrayList of Boat objects from the database file.
     *
     * @param databaseFileName The path to the serialized database file.
     * @return The deserialized ArrayList of Boat objects.
     */
    @SuppressWarnings("unchecked")
    private static ArrayList<Boat> loadFromDatabase(String databaseFileName) {

        ArrayList<Boat> fleet;
        ObjectInputStream objectInput;

        fleet = new ArrayList<Boat>();
        objectInput = null;

        try {
            objectInput = new ObjectInputStream(new FileInputStream(databaseFileName));
            fleet = (ArrayList<Boat>) objectInput.readObject();
        } catch (IOException | ClassNotFoundException loadException) {
            System.out.println("Error loading database file: " + loadException.getMessage());
        } finally {
            if (objectInput != null) {
                try {
                    objectInput.close();
                } catch (IOException closeException) {
                    System.out.println("Error closing database file: "
                            + closeException.getMessage());
                }
            }
        }

        return fleet;

    } // end of loadFromDatabase method
//-----------------------------------------------------------------------------
    /**
     * Saves the fleet ArrayList as a single serialized object to the database file.
     *
     * @param databaseFileName The path to the serialized database file.
     * @param fleet            The list of boats to persist.
     */
    private static void saveToDatabase(String databaseFileName, ArrayList<Boat> fleet) {

        ObjectOutputStream objectOutput;

        objectOutput = null;

        try {
            objectOutput = new ObjectOutputStream(new FileOutputStream(databaseFileName));
            objectOutput.writeObject(fleet);
        } catch (IOException saveException) {
            System.out.println("Error saving database file: " + saveException.getMessage());
        } finally {
            if (objectOutput != null) {
                try {
                    objectOutput.close();
                } catch (IOException closeException) {
                    System.out.println("Error closing database file: "
                            + closeException.getMessage());
                }
            }
        }

    } // end of saveToDatabase method
//-----------------------------------------------------------------------------
    /**
     * Finds the index of a boat matching the given name (case-insensitive).
     *
     * @param fleet      The list of boats to search.
     * @param targetName The boat name to look for.
     * @return The index of the boat in fleet, or -1 if not found.
     */
    private static int findBoatIndex(ArrayList<Boat> fleet, String targetName) {

        int boatIndex;

        for (boatIndex = 0; boatIndex < fleet.size(); boatIndex++) {
            if (fleet.get(boatIndex).getBoatName().equalsIgnoreCase(targetName.trim())) {
                return boatIndex;
            }
        }

        return -1;

    } // end of findBoatIndex method
//-----------------------------------------------------------------------------
    /**
     * Prints the fleet report including each boat and the total paid and spent amounts.
     *
     * @param fleet The list of boats in the fleet.
     */
    private static void printFleet(ArrayList<Boat> fleet) {

        int boatIndex;
        double totalPaid;
        double totalSpent;
        Boat currentBoat;

        totalPaid = 0.0;
        totalSpent = 0.0;

        System.out.println("\nFleet report:");

        for (boatIndex = 0; boatIndex < fleet.size(); boatIndex++) {
            currentBoat = fleet.get(boatIndex);
            System.out.println(currentBoat.toString());
            totalPaid += currentBoat.getPurchasePrice();
            totalSpent += currentBoat.getExpenses();
        }

        System.out.printf("    Total                                             : "
                + "Paid $%9.2f : Spent $%9.2f%n%n", totalPaid, totalSpent);

    } // end of printFleet method
//-----------------------------------------------------------------------------
    /**
     * Prompts the user for a CSV-formatted boat line and adds the boat to the fleet.
     *
     * @param fleet The list of boats to add to.
     */
    private static void addBoat(ArrayList<Boat> fleet) {

        String csvLine;

        System.out.print("Please enter the new boat CSV data          : ");
        csvLine = keyboard.nextLine();
        fleet.add(parseBoatCsvLine(csvLine));
        System.out.println();

    } // end of addBoat method
//-----------------------------------------------------------------------------
    /**
     * Prompts for a boat name and removes the matching boat from the fleet if found.
     *
     * @param fleet The list of boats to remove from.
     */
    private static void removeBoat(ArrayList<Boat> fleet) {

        String boatName;
        int foundIndex;

        System.out.print("Which boat do you want to remove?           : ");
        boatName = keyboard.nextLine();
        foundIndex = findBoatIndex(fleet, boatName);

        if (foundIndex == -1) {
            System.out.println("Cannot find boat " + boatName + "\n");
        } else {
            fleet.remove(foundIndex);
            System.out.println();
        }

    } // end of removeBoat method
//-----------------------------------------------------------------------------
    /**
     * Prompts for a boat name and expense amount, enforcing the Commodore's policy
     * that cumulative expenses cannot exceed the boat's purchase price.
     *
     * @param fleet The list of boats in the fleet.
     */
    private static void processExpense(ArrayList<Boat> fleet) {

        String boatName;
        int foundIndex;
        double expenseAmount;
        double remainingBudget;
        Boat targetBoat;

        System.out.print("Which boat do you want to spend on?         : ");
        boatName = keyboard.nextLine();
        foundIndex = findBoatIndex(fleet, boatName);

        if (foundIndex == -1) {
            System.out.println("Cannot find boat " + boatName + "\n");
            return;
        }

        System.out.print("How much do you want to spend?              : ");
        expenseAmount = keyboard.nextDouble();
        keyboard.nextLine();

        targetBoat = fleet.get(foundIndex);

        if (targetBoat.authorizeExpense(expenseAmount)) {
            System.out.printf("Expense authorized, $%.2f spent.%n%n", expenseAmount);
        } else {
            remainingBudget = targetBoat.getPurchasePrice() - targetBoat.getExpenses();
            System.out.printf("Expense not permitted, only $%.2f left to spend.%n%n",
                    remainingBudget);
        }

    } // end of processExpense method
//-----------------------------------------------------------------------------
    /**
     * Main entry point for the Fleet Management System.
     *
     * @param args Optional command-line argument specifying the initial CSV file name.
     */
    public static void main(String[] args) {

        ArrayList<Boat> fleet;
        String menuInput;
        char menuChoice;

        System.out.println("Welcome to the Fleet Management System");
        System.out.println("--------------------------------------\n");

        if (args.length > 0) {
            fleet = loadFromCsv(args[0]);
        } else {
            fleet = loadFromDatabase(DATABASE_FILE_NAME);
        }

        menuChoice = ' ';

        do {
            System.out.print("(P)rint, (A)dd, (R)emove, (E)xpense, e(X)it : ");
            menuInput = keyboard.nextLine().trim().toUpperCase();

            if (menuInput.length() == 1) {
                menuChoice = menuInput.charAt(0);
            } else {
                menuChoice = ' ';
            }

            switch (menuChoice) {
                case 'P':
                    printFleet(fleet);
                    break;
                case 'A':
                    addBoat(fleet);
                    break;
                case 'R':
                    removeBoat(fleet);
                    break;
                case 'E':
                    processExpense(fleet);
                    break;
                case 'X':
                    saveToDatabase(DATABASE_FILE_NAME, fleet);
                    System.out.println("\nExiting the Fleet Management System");
                    break;
                default:
                    System.out.println("Invalid menu option, try again");
                    break;
            }
        } while (menuChoice != 'X');

    } // end of main method
//-----------------------------------------------------------------------------
} // end of FleetManagement class
//=============================================================================