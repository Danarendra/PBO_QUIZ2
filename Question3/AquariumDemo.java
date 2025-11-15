package Question3;

import java.util.ArrayList;

public class AquariumDemo {
    public static void main(String[] args) {
        
        ArrayList<Fish> fishes = new ArrayList<>();
        fishes.add(new Goldfish("Hook", 5));
        fishes.add(new Shark("Line", 200));
        fishes.add(new Clownfish("Sinker", 7));

        Aquarium myAquarium = new Aquarium();

        System.out.println("=== Aquarium Observation Log ===");
        for (Fish f : fishes) {
            myAquarium.observeFish(f);
        }
    }
}
