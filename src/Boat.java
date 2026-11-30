import java.io.Serializable;

/**
 * Creates a single boat represented by an object. Stores the information about the boat.
 * The boats contain variables including type, name, model, year, length, and purchase price.
 * @author Layla
 */

public class Boat implements Serializable{

    // DECLARING CONSTANTS
    private static final double INITIAL_EXPENSES = 0.0;

    // DECLARING VARIABLES
    private String boatName;

    /**
     * The enum BoatType represents the two types of boats that can be owned by the club.
     */
    public enum BoatType{SAILING, POWER};
    private BoatType boatType;

    private int boatYear;

    private String boatModel;

    private int boatLength;

    private double boatPurchasePrice;

    private double boatExpenses;

    private double boatRemainingBudget;

    /**
     * Constructs a Boat object with the specified information.
     * Initializes expenses to zero.
     * @param boatType the type of boat (SAILING or POWER)
     * @param boatName the name of the boat
     * @param boatYear the year the boat was manufactured
     * @param boatModel the make/model of the boat
     * @param boatLength the boat length in feet
     * @param boatPurchasePrice the original purchase price
     */
    public Boat(String boatName, BoatType boatType, int boatYear, String boatModel, int boatLength, double boatPurchasePrice) {
        this.boatName = boatName;
        this.boatType = boatType;
        this.boatYear = boatYear;
        this.boatModel = boatModel;
        this.boatLength = boatLength;
        this.boatPurchasePrice = boatPurchasePrice;

        this.boatExpenses = INITIAL_EXPENSES;
        this.boatRemainingBudget = this.boatPurchasePrice;
    }

    // ESTABLISHING get METHODS TO RETRIEVE DATA

    /**
     * Method to obtain name of boat
     * @return the boat name
     */
    public String getName(){
        return this.boatName;
    }// END OF getName() METHOD

    /**
     * Method to get purchase price
     * @return the price of the boat
     */
    public double getPurchasePrice(){
        return this.boatPurchasePrice;
    }// END OF getPurchasePrice() METHOD

    /**
     * Returns maintenance expenses
     * @return the cost of expenses for the boat
     */
    public double getExpenses(){
        return this.boatExpenses;
    }// END OF getExpenses() METHOD

    /**
     * Calculates the remaining amount of money that may be spent on a boat
     * while still abiding by the Coconut Grove Sailing Club's policies.
     * @return remaining budget for expenses
     */
    public double getRemainingBudget(){
        this.boatRemainingBudget = this.boatPurchasePrice - this.boatExpenses;
        return this.boatRemainingBudget;
    }// END OF getRemainingBudget() METHOD

    /**
     * Tests whether a maintenance request can be approved.
     * Only approved if the amount requested would not let the boat expenses exceed purchasing price.
     * @param amountRequested
     * @return true if the expense is approved
     * @return false otherwise
     */
    public boolean addExpense(double amountRequested){
        if (this.boatExpenses + amountRequested <= this.boatPurchasePrice){
            this.boatExpenses += amountRequested;
            this.boatRemainingBudget -= amountRequested;

            return true;
        }

        else{
            return false;
        }
    }// END OF addExpense() METHOD

    /**
     * Formats a string to display boat data
     * @return the string of boat data
     */
    public String toString(){
        return String.format("%-8s %-20s %4d %-10s %3d' : Paid $%9.2f : Spent $%9.2f", boatType, boatName, boatYear, boatModel, boatLength, boatPurchasePrice, boatExpenses);
    }// END OF toString METHOD


}// END OF Boat CLASS
