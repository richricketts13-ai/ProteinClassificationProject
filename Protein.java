public class Protein {
    //Fields
    private final String name;
    private final String sequence;
    private final String function;


    //Constructor
    public Protein(String name, String sequence, String function) {

        this.name = name;
        this.sequence = sequence;
        this.function = function;
    }

    //Methods - Getters and Setters
    public String getName() {
        return name;
    }

    public String getSequence() {
        return sequence;
    }

    public String getFunction() {
        return function;
    }

    public void displayInfo() {

        System.out.println("Name: " + name);
        System.out.println("Sequence: " + sequence);
        System.out.println("Function: " + function);    
    }

    public String getType() {
        return "Generic Protein";
    }




}