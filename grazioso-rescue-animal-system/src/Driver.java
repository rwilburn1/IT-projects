import java.util.ArrayList;
import java.util.Scanner;

/**
 * Driver.java
 * Main driver class for the Grazioso Salvare Rescue Animal System.
 * Manages lists of dogs and monkeys, and provides a menu-driven interface
 * for intaking animals, reserving animals, and printing animal information.
 */
public class Driver {

    // ArrayLists to store all dogs and monkeys in the system
    private static ArrayList<Dog> dogList = new ArrayList<Dog>();
    private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>(); // Added monkey list

    public static void main(String[] args) {

        // Populate the lists with test data
        initializeDogList();
        initializeMonkeyList();

        // Create a single Scanner to be reused across all methods
        Scanner scanner = new Scanner(System.in);
        String menuSelection = ""; // Stores the user's menu choice

        // ---------------------------------------------------------------
        // Main menu loop — runs until the user enters 'q' to quit
        // Includes input validation: invalid entries print an error and
        // loop again rather than crashing or silently ignoring input.
        // ---------------------------------------------------------------
        do {
            displayMenu();
            menuSelection = scanner.nextLine().trim(); // Read and trim whitespace

            switch (menuSelection) {
                case "1":
                    intakeNewDog(scanner);
                    break;
                case "2":
                    intakeNewMonkey(scanner);
                    break;
                case "3":
                    reserveAnimal(scanner);
                    break;
                case "4":
                    // Print all dogs in the system
                    printAnimals("dog");
                    break;
                case "5":
                    // Print all monkeys in the system
                    printAnimals("monkey");
                    break;
                case "6":
                    // Print all animals that are "in service" and not reserved
                    printAnimals("available");
                    break;
                case "q":
                    System.out.println("Exiting the Rescue Animal System. Goodbye!");
                    break;
                default:
                    // Input validation: notify user of invalid selection
                    System.out.println("\n\nInvalid menu selection. Please enter 1–6 or q.\n\n");
                    break;
            }

        } while (!menuSelection.equals("q")); // Keep looping until user quits

        scanner.close(); // Close scanner when done
    }


    // ---------------------------------------------------------------
    // Displays the main menu options to the user
    // ---------------------------------------------------------------
    public static void displayMenu() {
        System.out.println("\n\n");
        System.out.println("\t\t\t\tRescue Animal System Menu");
        System.out.println("[1] Intake a new dog");
        System.out.println("[2] Intake a new monkey");
        System.out.println("[3] Reserve an animal");
        System.out.println("[4] Print a list of all dogs");
        System.out.println("[5] Print a list of all monkeys");
        System.out.println("[6] Print a list of all animals that are not reserved");
        System.out.println("[q] Quit application");
        System.out.println();
        System.out.println("Enter a menu selection");
    }


    // ---------------------------------------------------------------
    // Adds sample dogs to the dog list for testing purposes
    // ---------------------------------------------------------------
    public static void initializeDogList() {
        Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake", false, "United States");
        Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false, "United States");
        Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true, "Canada");

        dogList.add(dog1);
        dogList.add(dog2);
        dogList.add(dog3);
    }


    // ---------------------------------------------------------------
    // Adds sample monkeys to the monkey list for testing purposes
    // ---------------------------------------------------------------
    public static void initializeMonkeyList() {
        Monkey monkey1 = new Monkey("Charlie", "Capuchin", "male", "2", "3.5",
                "12.0", "14.0", "18.0", "01-15-2021", "Brazil",
                "in service", false, "United States");
        Monkey monkey2 = new Monkey("Lulu", "Macaque", "female", "3", "4.1",
                "10.5", "12.0", "16.0", "06-20-2022", "Japan",
                "Phase II", false, "United States");

        monkeyList.add(monkey1);
        monkeyList.add(monkey2);
    }


    // ---------------------------------------------------------------
    // Intakes a new dog into the system.
    // Prompts the user for all dog attributes, validates that the dog
    // is not already in the system, then adds it to the dog list.
    // ---------------------------------------------------------------
    public static void intakeNewDog(Scanner scanner) {
        System.out.println("What is the dog's name?");
        String name = scanner.nextLine();

        // Input validation: check if dog already exists by name (case-insensitive)
        for (Dog dog : dogList) {
            if (dog.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis dog is already in our system\n\n");
                return; // Return to menu without adding a duplicate
            }
        }

        // Collect remaining dog attributes from the user
        System.out.println("What is the dog's breed?");
        String breed = scanner.nextLine();

        System.out.println("What is the dog's gender?");
        String gender = scanner.nextLine();

        System.out.println("What is the dog's age?");
        String age = scanner.nextLine();

        System.out.println("What is the dog's weight?");
        String weight = scanner.nextLine();

        System.out.println("What is the dog's acquisition date? (MM-DD-YYYY)");
        String acquisitionDate = scanner.nextLine();

        System.out.println("What is the dog's acquisition country?");
        String acquisitionCountry = scanner.nextLine();

        System.out.println("What is the dog's training status?");
        String trainingStatus = scanner.nextLine();

        System.out.println("Is the dog reserved? (true/false)");
        boolean reserved = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("What is the dog's in-service country?");
        String inServiceCountry = scanner.nextLine();

        // Instantiate the new dog and add it to the dog list
        Dog newDog = new Dog(name, breed, gender, age, weight,
                acquisitionDate, acquisitionCountry,
                trainingStatus, reserved, inServiceCountry);
        dogList.add(newDog);

        System.out.println("\n\nNew dog \"" + name + "\" has been added to the system.\n\n");
    }


    // ---------------------------------------------------------------
    // Intakes a new monkey into the system.
    // Validates that the monkey is not already in the system and that
    // the specified species is one of the allowed training species.
    // ---------------------------------------------------------------
    public static void intakeNewMonkey(Scanner scanner) {
        System.out.println("What is the monkey's name?");
        String name = scanner.nextLine();

        // Input validation: check if monkey already exists by name (case-insensitive)
        for (Monkey monkey : monkeyList) {
            if (monkey.getName().equalsIgnoreCase(name)) {
                System.out.println("\n\nThis monkey is already in our system\n\n");
                return; // Return to menu without adding a duplicate
            }
        }

        // Input validation: ensure the species is one of the six allowed types
        System.out.println("What is the monkey's species?");
        System.out.println("Allowed species: Capuchin, Guenon, Macaque, Marmoset, Squirrel monkey, Tamarin");
        String species = scanner.nextLine();

        boolean validSpecies = false;
        for (String allowed : Monkey.ALLOWED_SPECIES) {
            if (allowed.equalsIgnoreCase(species)) {
                validSpecies = true;
                species = allowed; // Normalize capitalization to match allowed list
                break;
            }
        }

        if (!validSpecies) {
            // Species is not on the approved list — reject and return to menu
            System.out.println("\n\nInvalid species. \"" + species + "\" is not an approved training species.\n\n");
            return;
        }

        // Collect remaining monkey attributes from the user
        System.out.println("What is the monkey's gender?");
        String gender = scanner.nextLine();

        System.out.println("What is the monkey's age?");
        String age = scanner.nextLine();

        System.out.println("What is the monkey's weight?");
        String weight = scanner.nextLine();

        System.out.println("What is the monkey's tail length?");
        String tailLength = scanner.nextLine();

        System.out.println("What is the monkey's height?");
        String height = scanner.nextLine();

        System.out.println("What is the monkey's body length?");
        String bodyLength = scanner.nextLine();

        System.out.println("What is the monkey's acquisition date? (MM-DD-YYYY)");
        String acquisitionDate = scanner.nextLine();

        System.out.println("What is the monkey's acquisition country?");
        String acquisitionCountry = scanner.nextLine();

        System.out.println("What is the monkey's training status?");
        String trainingStatus = scanner.nextLine();

        System.out.println("Is the monkey reserved? (true/false)");
        boolean reserved = Boolean.parseBoolean(scanner.nextLine());

        System.out.println("What is the monkey's in-service country?");
        String inServiceCountry = scanner.nextLine();

        // Instantiate the new monkey and add it to the monkey list
        Monkey newMonkey = new Monkey(name, species, gender, age, weight,
                tailLength, height, bodyLength,
                acquisitionDate, acquisitionCountry,
                trainingStatus, reserved, inServiceCountry);
        monkeyList.add(newMonkey);

        System.out.println("\n\nNew monkey \"" + name + "\" has been added to the system.\n\n");
    }


    // ---------------------------------------------------------------
    // Reserves an available animal based on type and in-service country.
    // Finds the first unreserved, "in service" animal that matches both
    // criteria and marks it as reserved. If none found, notifies user.
    // ---------------------------------------------------------------
    public static void reserveAnimal(Scanner scanner) {
        System.out.println("What type of animal would you like to reserve? (dog/monkey)");
        String animalType = scanner.nextLine().trim().toLowerCase();

        System.out.println("What is the in-service country?");
        String country = scanner.nextLine().trim();

        // Search the appropriate list for a matching, available animal
        if (animalType.equals("dog")) {
            for (Dog dog : dogList) {
                // Animal must be fully trained ("in service") and not already reserved
                if (dog.getTrainingStatus().equalsIgnoreCase("in service")
                        && !dog.getReserved()
                        && dog.getInServiceCountry().equalsIgnoreCase(country)) {
                    dog.setReserved(true); // Mark the animal as reserved
                    System.out.println("\n\nDog \"" + dog.getName() + "\" has been reserved.\n\n");
                    return;
                }
            }
        } else if (animalType.equals("monkey")) {
            for (Monkey monkey : monkeyList) {
                if (monkey.getTrainingStatus().equalsIgnoreCase("in service")
                        && !monkey.getReserved()
                        && monkey.getInServiceCountry().equalsIgnoreCase(country)) {
                    monkey.setReserved(true); // Mark the animal as reserved
                    System.out.println("\n\nMonkey \"" + monkey.getName() + "\" has been reserved.\n\n");
                    return;
                }
            }
        } else {
            // User entered an invalid animal type
            System.out.println("\n\nInvalid animal type. Please enter \"dog\" or \"monkey\".\n\n");
            return;
        }

        // No matching available animal was found
        System.out.println("\n\nNo available " + animalType
                + " found in service in \"" + country + "\".\n\n");
    }


    // ---------------------------------------------------------------
    // Prints animal information based on the listType parameter:
    //   "dog"       — prints all dogs in the system
    //   "monkey"    — prints all monkeys in the system
    //   "available" — prints all animals that are "in service" and NOT reserved
    //                 (combines both dogs and monkeys)
    // Output includes: name, status, acquisition country, reserved status
    // ---------------------------------------------------------------
    public static void printAnimals(String listType) {

        if (listType.equals("dog")) {
            // Print the full list of dogs
            System.out.println("\n--- Dog List ---");
            if (dogList.isEmpty()) {
                System.out.println("No dogs currently in the system.");
            } else {
                for (Dog dog : dogList) {
                    System.out.println("Name: " + dog.getName()
                            + " | Status: " + dog.getTrainingStatus()
                            + " | Acquisition Country: " + dog.getAcquisitionLocation()
                            + " | Reserved: " + dog.getReserved());
                }
            }

        } else if (listType.equals("monkey")) {
            // Print the full list of monkeys
            System.out.println("\n--- Monkey List ---");
            if (monkeyList.isEmpty()) {
                System.out.println("No monkeys currently in the system.");
            } else {
                for (Monkey monkey : monkeyList) {
                    System.out.println("Name: " + monkey.getName()
                            + " | Species: " + monkey.getSpecies()
                            + " | Status: " + monkey.getTrainingStatus()
                            + " | Acquisition Country: " + monkey.getAcquisitionLocation()
                            + " | Reserved: " + monkey.getReserved());
                }
            }

        } else if (listType.equals("available")) {
            // Print all animals that are fully trained and not yet reserved
            // This combines both dogs and monkeys into one "available" list
            System.out.println("\n--- Available (In Service, Not Reserved) Animals ---");
            boolean anyFound = false;

            // Check dogs for availability
            for (Dog dog : dogList) {
                if (dog.getTrainingStatus().equalsIgnoreCase("in service") && !dog.getReserved()) {
                    System.out.println("[Dog] Name: " + dog.getName()
                            + " | Status: " + dog.getTrainingStatus()
                            + " | Acquisition Country: " + dog.getAcquisitionLocation()
                            + " | Reserved: " + dog.getReserved());
                    anyFound = true;
                }
            }

            // Check monkeys for availability
            for (Monkey monkey : monkeyList) {
                if (monkey.getTrainingStatus().equalsIgnoreCase("in service") && !monkey.getReserved()) {
                    System.out.println("[Monkey] Name: " + monkey.getName()
                            + " | Species: " + monkey.getSpecies()
                            + " | Status: " + monkey.getTrainingStatus()
                            + " | Acquisition Country: " + monkey.getAcquisitionLocation()
                            + " | Reserved: " + monkey.getReserved());
                    anyFound = true;
                }
            }

            if (!anyFound) {
                System.out.println("No available animals found.");
            }

        } else {
            // Guard against unexpected listType values
            System.out.println("Unknown list type: " + listType);
        }
    }
}
