public class TransportProtein extends Protein {

    //Fields
    private final String transportedMolecule;

    //Constructor
    public TransportProtein(String name, String sequence, String function, String transportedMolecule) {

        super(name, sequence, function);

        this.transportedMolecule = transportedMolecule;

    }

    //Methods
    public String getTransportedMolecule() {
        
        return transportedMolecule;
    }

    @Override
    public void displayInfo() {

        super.displayInfo();
        System.out.println("Transported Molecule: " + transportedMolecule);
        System.out.println();
    }

    @Override
    public String getType() {

        return "Transport Protein";
    }






    
}
