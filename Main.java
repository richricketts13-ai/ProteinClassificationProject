import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        ArrayList<Protein> proteins = new ArrayList<>();

        proteins.add(new Enzyme("Amylase", "ATGC", "Breaks Starch", "Hydrolysis" ));

        proteins.add(new StructuralProtein("Collagen", "GGGCCC", "Provides structure", "Fibrous" ));

        proteins.add(new TransportProtein("Hemoglobin", "TTTAAA", "Carries oxygen", "Oxygen"));

        while (true) {

            runMenu();

            int choice = input.nextInt();

            input.nextLine();

            switch (choice) {
                case 1 -> {
                    if (proteins.isEmpty()) {

                        System.out.println("No proteins found.\n");
                    } else {

                        for (Protein p : proteins) {

                            System.out.println("--------------------------------");

                            p.displayInfo();

                            System.out.println("Type: " + p.getType());

                            
                        }
                          System.out.println("--------------------------------");
                    }
                }
                case 2 -> {
                    System.out.println("Enter Protein Type (1. Enzyme, 2. Structural Protein, 3. Transport Protein): ");
                    int type = input.nextInt();
                    input.nextLine();

                    if (type < 1 || type > 3) {
                        System.out.println("Invalid choice.\n");
                        continue;
                    }

                    System.out.println("Enter name: ");
                    String name = input.nextLine();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        continue;
                    }

                    System.out.println("Enter sequence: ");
                    String sequence = input.nextLine();
                    sequence = sequence.toUpperCase();

                    if (sequence.isEmpty()) {
                        System.out.println("Sequence cannot be empty.");
                        continue;
                    }

                    if (!sequence.matches("[ATGCatgc]+")) {
                        System.out.println("Invalid sequence.");
                        continue;
                    }

                    System.out.println("Enter function: ");
                    String function = input.nextLine();

                    if (function.isEmpty()) {
                        System.out.println("Function cannot be empty.");
                        continue;
                    }

                    switch (type) {
                        case 1 -> {
                            System.out.println("Enter catalytic activity: ");
                            String catalyticActivity = input.nextLine();
                            proteins.add(new Enzyme(name, sequence, function, catalyticActivity));
                            System.out.println("Enzyme added successfully.\n");
                        }
                        case 2 -> {
                            System.out.println("Enter Structure Type: ");
                            String structureType = input.nextLine();
                            proteins.add(new StructuralProtein(name, sequence, function, structureType));
                            System.out.println("Structural Protein added successfully.\n");
                        }
                        case 3 -> {
                            System.out.println("Enter transported molecule: ");
                            String transportedMolecule = input.nextLine();
                            proteins.add(new TransportProtein(name, sequence, function, transportedMolecule));
                            System.out.println("Transport Protein added successfully.\n");
                        }
                        default -> {
                            System.out.println("Invalid choice.");
                        }
                    }

                }
                case 3 -> {
                    System.out.println("Enter name ");

                    String name = input.nextLine();

                    boolean found = false;

                    for (Protein p : proteins) {
                        if (p.getName().equalsIgnoreCase(name)) {

                            p.displayInfo();

                            System.out.println("Type: " + p.getType());

                            found = true;

                            System.out.println();
                        }
                    }
                    if (found == false) {

                        System.out.println("Protein not found.");
                    } 
                    System.out.println();
                }
                case 4 -> {
                    System.out.println("Enter name: ");
                    String name = input.nextLine();

                    boolean removed = proteins.removeIf(p -> p.getName().equalsIgnoreCase(name));

                    if (removed) {

                        System.out.println("Protein removed.\n");

                    } else {

                        System.out.println("Protein not found.");
                        
                    }
                }
                case 5 -> {
                    int enzymes = 0;
                    int structuralProteins = 0;
                    int transportProteins = 0;

                    for (Protein p : proteins) {
                        if (p instanceof Enzyme) {
                            enzymes++;
                        }
                        else if (p instanceof StructuralProtein) {
                            structuralProteins++;
                        }
                        else if (p instanceof TransportProtein) {
                            transportProteins++;
                        }
                    }
                    System.out.println("Number of Enzymes: " + enzymes);
                    System.out.println("Number of Structural Proteins: " + structuralProteins);
                    System.out.println("Number of Transport Proteins: " + transportProteins);
                    System.out.println();
                    }
                case 6 -> {
                    Comparator<Protein> comparator = (a, b) -> a.getName().compareToIgnoreCase(b.getName());
                    proteins.sort(comparator);
                    System.out.println("Proteins sorted by name.");
                    System.out.println();
                }
                case 7 -> {
                    System.out.println("Goodbye!");
                    input.close();
                    return;

                }
                default -> {
                    System.out.println("Invalid choice.\n");
                }
            } 







        }



    }

public static void runMenu() {
        System.out.println("1. Display All Proteins");
        System.out.println("2. Add Protein");
        System.out.println("3. Search Protein by Name");
        System.out.println("4. Remove Protein");
        System.out.println("5. Count Protein Types");
        System.out.println("6. Sort Proteins by Name");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
     }





}









