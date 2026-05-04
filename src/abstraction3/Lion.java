package abstraction3;

public class Lion extends Animal {

    public Lion() {
        super();
        System.out.println("LION inherits Animal");
    }

    public Lion(String name) {
        super(name);
        System.out.println("LION inherits Animal");
    }

    public void display() {
        System.out.println("Lion Display");
    }

    @Override
    void sound() {
        System.out.println("Sound: Roar");
    }

    @Override
    void food() {
        System.out.println("Food: Meat");
    }

    public void displayAll() {
        display();
        numOfEyes();
        numOfLimbs();
        sound();
        food();
    }
}