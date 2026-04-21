public class Enzyme extends Protein {
    
    //Fields
    private final String catalyticActivity;

    //Constructor
    public Enzyme(String name, String sequence, String function, String catalyticActivity) {

        super(name, sequence, function);

        this.catalyticActivity = catalyticActivity;
    }

    //Methods 
    public String getCatalyticActivity() {
        return catalyticActivity;
    }
    
    @Override
    public String getType() {
        return "Enzyme";
    }
    
    @Override 
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Catalytic Activity: " + catalyticActivity);
        System.out.println();

    }



    
}
