package abstraction3;

public class Giraffe extends Animal {

    public Giraffe() {
        super();
        System.out.println("GIRAFFE inherits Animal");
    }

    public Giraffe(String name) {
        super(name);
        System.out.println("GIRAFFE inherits Animal");
    }

    public void display() {
        System.out.println("Giraffe Display");
    }

    @Override
    void sound() {
        System.out.println("Sound: Bleat");
    }

    @Override
    void food() {
        System.out.println("Food: Plant based");
    }

    public void displayAll() {
        display();
        numOfEyes();
        numOfLimbs();
        sound();
        food();
    }
}