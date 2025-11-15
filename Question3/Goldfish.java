package Question3;

public class Goldfish extends Fish {
    public Goldfish(String name, double size) {
        super(name, size);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Goldfish) makes small bubble sounds!");
    }

    public void eatFlakes() {
        System.out.println(name + " is eating fish flakes.");
    }
}