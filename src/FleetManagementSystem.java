import java.util.*;
import java.io.*;

/**
 * Stores boats in an array list for the Coconut Grove Sailing Club.
 * The array list can then have a series of menu options ran on it, such as print menu, add/remove boats, and expense requests.
 * @author Layla
 */

public class FleetManagementSystem {

    private static ArrayList<Boat> fleet = new ArrayList<>();

    private static final Scanner keyboard = new Scanner(System.in);

    private static final String PRINT_MENU = "P";
    private static final String ADD_BOAT = "A";
    private static final String REMOVE_BOAT = "R";
    private static final String EXPENSE_REQUEST = "E";
    private static final String EXIT_MENU = "X";

    /**
     * A main method to start the Fleet Management System.
     * Loads data from CSV and DB files and runs menu options.
     * Saves fleet data on exiting the menu.
     * @param args aka command line
     */
    public static void main(String[] args) {

        // TESTING IF CSV HAS ALREADY BEEN LOADED
        if (args.length > 0){
            loadFromCSV(args[0]);
        }
        else{
            loadDataBase();
        }

        displayMenu();

        System.out.println("Exiting Fleet Management System");

        saveDataBase();

    }// END OF main METHOD

    /**
     * Creates boat objects based on the data from the CSV file.
     * The boats are then added to the fleet array.
     * @param fleetDataCSV which includes the data from the CSV file.
     */
    private static void loadFromCSV(String fleetDataCSV) {
        try{
            Scanner dataScanner = new Scanner(new File(fleetDataCSV));

            while (dataScanner.hasNextLine()) {
                String currentLine = dataScanner.nextLine();
                String[] CSVData = currentLine.split(",");

                //ADDING CSV VALUES TO VARIABLES FOR A BOAT OBJECT
                Boat.BoatType type = Boat.BoatType.valueOf(CSVData[0].toUpperCase());

                String name = CSVData[1];

                int year = Integer.parseInt(CSVData[2]);

                String model = CSVData[3];

                int length = Integer.parseInt(CSVData[4]);

                double purchasePrice = Double.parseDouble(CSVData[5]);

                //CREATE NEW BOAT OBJECT
                Boat newBoat = new Boat(name, type, year, model, length, purchasePrice);

                //ADD newBoat TO fleet ARRAY
                fleet.add(newBoat);
            }
            dataScanner.close();
        } catch (FileNotFoundException error){
            System.out.println("Error loading FleetData.csv");
        }

    }// END OF loadFromCSV METHOD

    /**
     * Loads FleetData.db file if this is not the first run.
     */
    private static void loadDataBase(){
        try{
            ObjectInputStream dataBaseInput = new ObjectInputStream(new FileInputStream("FleetData.db"));
            fleet = (ArrayList<Boat>) dataBaseInput.readObject();

            dataBaseInput.close();

        } catch (IOException exception){
            System.out.println("Error loading FleetData.db");
        }
        catch (ClassNotFoundException anotherError){
            System.out.println("Boat class not found");
        }

    }// END OF loadDataBase METHOD

    /**
     * Displays a menu to the user. User repeatedly can run the menu options until they exit the program.
     * The actions the menu runs includes printing the fleet array, adding or removing boats, and requesting expenses.
     */
    private static void displayMenu(){
        // WELCOME MESSAGE
        System.out.println("Welcome to the Fleet Management System");
        System.out.println("--------------------------------------");

        // CREATE LOOP FOR USER INPUT
        String choice;

        do {
            System.out.println("(P)rint, (A)dd, (R)emove, (E)xpense), e(X)it");
            choice = keyboard.nextLine().toUpperCase();

            switch(choice){
                case PRINT_MENU:
                    printFleet();
                    break;

                case ADD_BOAT:
                    addBoat(keyboard);
                    break;

                case REMOVE_BOAT:
                    removeBoat(keyboard);
                    break;

                case EXPENSE_REQUEST:
                    requestExpense(keyboard);
                    break;

                case EXIT_MENU:
                    break;

                default:
                    System.out.println("Invalid menu option, try again");
            }
        } while (!choice.equals("X"));
    }// END OF displayMenu() METHOD

    /**
     * Prints the fleet data from the array list.
     * Also prints total costs and expenses.
     */
    private static void printFleet(){
        double totalPaid = 0.0;
        double totalSpent = 0.0;

        System.out.println("\nFleet Report: ");
        for(int index = 0; index < fleet.size(); index++){
            Boat boat = fleet.get(index);

            System.out.println(boat);

            totalPaid += boat.getPurchasePrice();

            totalSpent += boat.getExpenses();

        }

        System.out.println("Total: Paid: $" + totalPaid + " Spent: " + totalSpent);
    }// END OF printFleet() METHOD

    /**
     * Adds a new boat to the fleet array.
     * @param keyboard that intakes new boat data
     */
    private static void addBoat(Scanner keyboard){
        System.out.println("Please enter the new boat CSV data: ");
        String userLine = keyboard.nextLine();

        String[] boatData = userLine.split(",");

        Boat.BoatType type = Boat.BoatType.valueOf(boatData[0].toUpperCase());

        String name = boatData[1];

        int year = Integer.parseInt(boatData[2]);

        String model = boatData[3];

        int length = Integer.parseInt(boatData[4]);

        double purchasePrice = Double.parseDouble(boatData[5]);

        Boat addedBoat = new Boat(name, type, year, model, length, purchasePrice);

        fleet.add(addedBoat);
    }// END OF addBoat(Scanner) METHOD

    /**
     * Removes a boat from the fleet.
     * Checks if the boat exists before removing.
     * @param keyboard that intakes the name of boat to be removed
     */
    private static void removeBoat(Scanner keyboard){
        System.out.println("Which boat do you want to remove?: ");
        String removedBoatName = keyboard.nextLine();

        Boat removedBoat = findBoat(removedBoatName);

        if (removedBoat == null){
            System.out.println("Cannot find boat " + removedBoatName);
        }
        else{
            fleet.remove(removedBoat);
        }
    }// END OF removeBoat(Scanner) METHOD

    /**
     * Processes a request for a maintenance costs.
     * @param keyboard for the name of the boat to spend money on
     */
    private static void requestExpense(Scanner keyboard){
        System.out.println("Which boat do you want to spend on?: ");

        String boatName = keyboard.nextLine();

        Boat spendingBoat = findBoat(boatName);

        if (spendingBoat == null){
            System.out.println("Cannot find boat " + boatName);
        }
        else{
            System.out.println("How much do you want to spend?: ");
            double amountRequested = Double.parseDouble(keyboard.nextLine());
            if (spendingBoat.addExpense(amountRequested)){
                System.out.println("Expense authorized, $" + amountRequested + " spent.");
            }
            else{
                System.out.println("Expense not permitted, only $" + spendingBoat.getRemainingBudget() + " left to spend.");
            }
        }
    }// END OF requestExpense(Scanner) METHOD

    /**
     * Tests the existence of a boat in the data array.
     * @param boatName
     * @return boat if exists
     * @return null otherwise
     */
    private static Boat findBoat(String boatName){
        for(int index = 0; index < fleet.size(); index++){
            Boat boat = fleet.get(index);

            if (boat.getName().equalsIgnoreCase(boatName)){
                return boat;
            }
        }

        return null;
    }// END OF findBoat(String) METHOD

    /**
     * Saves changes to database after menu is exited
     */
    private static void saveDataBase(){

        try{
            ObjectOutputStream dataBaseOutput = new ObjectOutputStream(new FileOutputStream("FleetData.db"));

            dataBaseOutput.writeObject(fleet);

            dataBaseOutput.close();

        } catch(IOException exception){
            System.out.println("Error saving fleet data to FleetData.db");
        }
    }// END OF saveDataBase() METHOD

}// END OF public FleetManagementSystem CLASS
