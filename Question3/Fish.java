package Question3;

import java.util.ArrayList;

public abstract class Fish {
    String name;
    double size;

    public Fish(String name, double size) {
        this.name = name;
        this.size = size;
    }

    public abstract void makeSound();
}
