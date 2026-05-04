package abstraction3;

import java.util.Scanner;

public class Utility {
    
    private Scanner scanner;

    public Utility() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Prompts the user if they have a name for the specific animal.
     * If 'Y' or 'y', it asks for the name and returns it.
     * Otherwise, returns null.
     */
    public String checkForName(String animalType) {
        System.out.print("Do you have a name for " + animalType + "? (Y/N): ");
        String response = scanner.nextLine();
        
        if (response.equalsIgnoreCase("Y")) {
            System.out.print("Enter the name: ");
            return scanner.nextLine();
        }
        return null;
    }

    /**
     * Returns a Lion object. If lionName is provided, it uses the 
     * parameterized constructor; otherwise, the default constructor.
     */
    public Lion getLionObject(String lionName) {
        if (lionName != null && !lionName.isEmpty()) {
            return new Lion(lionName);
        } else {
            return new Lion();
        }
    }

    /**
     * Returns a Giraffe object. If giraffeName is provided, it uses the 
     * parameterized constructor; otherwise, the default constructor.
     */
    public Giraffe getGiraffeObject(String giraffeName) {
        if (giraffeName != null && !giraffeName.isEmpty()) {
            return new Giraffe(giraffeName);
        } else {
            return new Giraffe();
        }
    }

    /**
     * Returns a Bear object. If bearName is provided, it uses the 
     * parameterized constructor; otherwise, the default constructor.
     */
    public Bear getBearObject(String bearName) {
        if (bearName != null && !bearName.isEmpty()) {
            return new Bear(bearName);
        } else {
            return new Bear();
        }
    }
}