import java.io.Serializable;

//=============================================================================
/**
 * Represents a boat in the Coconut Grove Sailing Club fleet
 *
 * @author Aaron Escobar
 *
 * @version 1.0
 */
public class Boat implements Serializable {
    //-----------------------------------------------------------------------------
    private BoatType boatType;
    private String boatName;
    private int manufactureYear;
    private String makeModel;
    private int lengthInFeet;
    private double purchasePrice;
    private double expenses;
//-----------------------------------------------------------------------------
    /**
     * Constructs a Boat with initial details and zero maintenance expenses.
     *
     * @param initialType    The category of boat (SAILING or POWER).
     * @param initialName    The name of the boat.
     * @param initialYear    The year of manufacture.
     * @param initialMake    The make/model of the boat.
     * @param initialLength  The length of the boat in feet.
     * @param initialPrice   The purchase price in dollars.
     */
    public Boat(BoatType initialType, String initialName, int initialYear,
                String initialMake, int initialLength, double initialPrice) {

        boatType = initialType;
        boatName = initialName;
        manufactureYear = initialYear;
        makeModel = initialMake;
        lengthInFeet = initialLength;
        purchasePrice = initialPrice;
        expenses = 0.0;

    } // end of Boat constructor
//-----------------------------------------------------------------------------
    /**
     * Returns the boat's name.
     *
     * @return The name of the boat.
     */
    public String getBoatName() {

        return boatName;

    } // end of getBoatName method
//-----------------------------------------------------------------------------
    /**
     * Returns the boat's purchase price.
     *
     * @return The purchase price in dollars.
     */
    public double getPurchasePrice() {

        return purchasePrice;

    } // end of getPurchasePrice method
//-----------------------------------------------------------------------------
    /**
     * Returns the cumulative maintenance expenses spent on the boat.
     *
     * @return The total expenses in dollars.
     */
    public double getExpenses() {

        return expenses;

    } // end of getExpenses method
//-----------------------------------------------------------------------------
    /**
     * Attempts to add an expense to the boat under the Commodore's policy that
     * total maintenance spending cannot exceed the purchase price.
     *
     * @param amount The requested expense amount in dollars.
     * @return true if the expense is authorized and recorded; false otherwise.
     */
    public boolean authorizeExpense(double amount) {

        if (expenses + amount <= purchasePrice) {
            expenses += amount;
            return true;
        }

        return false;

    } // end of authorizeExpense method
//-----------------------------------------------------------------------------
    /**
     * Formats the boat's details, purchase price, and expenses for the fleet report.
     *
     * @return A formatted single-line summary of the boat.
     */
    @Override
    public String toString() {

        return String.format("    %-7s %-20s %4d %-12s %2d' : Paid $%9.2f : Spent $%9.2f",
                boatType, boatName, manufactureYear, makeModel, lengthInFeet,
                purchasePrice, expenses);

    } // end of toString method
//-----------------------------------------------------------------------------
} // end of Boat class
//=============================================================================