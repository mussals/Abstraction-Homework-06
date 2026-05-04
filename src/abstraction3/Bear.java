package abstraction3;

public class Bear extends Animal {

    public Bear() {
        super();
        System.out.println("BEAR inherits Animal");
    }

    public Bear(String name) {
        super(name);
        System.out.println("BEAR inherits Animal");
    }

    public void display() {
        System.out.println("Bear Display");
    }

    @Override
    void sound() {
        System.out.println("Sound: Growl");
    }

    @Override
    void food() {
        System.out.println("Food: Meat and Plant based");
    }

    public void displayAll() {
        display();
        numOfEyes();
        numOfLimbs();
        sound();
        food();
    }
}