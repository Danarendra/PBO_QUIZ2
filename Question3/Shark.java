package Question3;

public class Shark extends Fish {
    public Shark(String name, double size) {
        super(name, size);
    }

    @Override
    public void makeSound() {
        System.out.println(name + " (Shark) swims silently but creates scary ripples!");
    }

    public void hunt() {
        System.out.println(name + " is hunting smaller fish!");
    }
}
