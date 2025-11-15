package Question3;

public class Clownfish extends Fish {
    public Clownfish(String name, double size) {
        super(name, size);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Clownfish) pops cheerful bubbles!");
    }

    public void hideInCoral() {
        System.out.println(name + " hides in coral reefs.");
    }
}
