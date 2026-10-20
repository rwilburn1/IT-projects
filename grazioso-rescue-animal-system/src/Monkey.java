/**
 * Monkey.java
 * Represents a monkey rescue animal for the Grazioso Salvare system.
 * Inherits shared animal attributes from RescueAnimal and adds
 * monkey-specific attributes: species, tailLength, height, and bodyLength.
 */
public class Monkey extends RescueAnimal {

    // ---------------------------------------------------------------
    // Allowed species for training eligibility (per specification)
    // ---------------------------------------------------------------
    public static final String[] ALLOWED_SPECIES = {
        "Capuchin", "Guenon", "Macaque", "Marmoset", "Squirrel monkey", "Tamarin"
    };

    // ---------------------------------------------------------------
    // Monkey-specific instance variables
    // ---------------------------------------------------------------
    private String species;      // Species of the monkey (must be an allowed type)
    private String tailLength;   // Tail length (stored as String for consistency with other fields)
    private String height;       // Height of the monkey
    private String bodyLength;   // Body length of the monkey

    // ---------------------------------------------------------------
    // Constructor — initializes all attributes (inherited + monkey-specific)
    // Mirrors the detailed constructor pattern used in Dog.java
    // ---------------------------------------------------------------
    public Monkey(String name, String species, String gender, String age,
                  String weight, String tailLength, String height, String bodyLength,
                  String acquisitionDate, String acquisitionCountry,
                  String trainingStatus, boolean reserved, String inServiceCountry) {

        // Set inherited RescueAnimal attributes via parent setters
        setName(name);
        setGender(gender);
        setAge(age);
        setWeight(weight);
        setAcquisitionDate(acquisitionDate);
        setAcquisitionLocation(acquisitionCountry);
        setTrainingStatus(trainingStatus);
        setReserved(reserved);
        setInServiceCountry(inServiceCountry);
        setAnimalType("monkey"); // Identifies this animal as a monkey in the system

        // Set monkey-specific attributes
        setSpecies(species);
        setTailLength(tailLength);
        setHeight(height);
        setBodyLength(bodyLength);
    }

    // ---------------------------------------------------------------
    // Accessor (getter) methods for monkey-specific attributes
    // ---------------------------------------------------------------

    /** Returns the species of the monkey */
    public String getSpecies() {
        return species;
    }

    /** Returns the tail length of the monkey */
    public String getTailLength() {
        return tailLength;
    }

    /** Returns the height of the monkey */
    public String getHeight() {
        return height;
    }

    /** Returns the body length of the monkey */
    public String getBodyLength() {
        return bodyLength;
    }

    // ---------------------------------------------------------------
    // Mutator (setter) methods for monkey-specific attributes
    // ---------------------------------------------------------------

    /** Sets the species of the monkey */
    public void setSpecies(String monkeySpecies) {
        species = monkeySpecies;
    }

    /** Sets the tail length of the monkey */
    public void setTailLength(String monkeyTailLength) {
        tailLength = monkeyTailLength;
    }

    /** Sets the height of the monkey */
    public void setHeight(String monkeyHeight) {
        height = monkeyHeight;
    }

    /** Sets the body length of the monkey */
    public void setBodyLength(String monkeyBodyLength) {
        bodyLength = monkeyBodyLength;
    }
}
