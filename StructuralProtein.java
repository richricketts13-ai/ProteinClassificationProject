public class StructuralProtein extends Protein {

    //Fields
    private final String structureType;

    //Constructor
    public StructuralProtein(String name, String sequence, String function, String structureType) {
        
        super(name, sequence, function);

        this.structureType = structureType;
    }

    //Methods
    public String getStructureType() {
        return structureType;
    }

    @Override
    public String getType() {
        return "Structural Protein";
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Structure Type: " + structureType);
        System.out.println();
    }
    
}
