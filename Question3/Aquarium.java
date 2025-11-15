package Question3;

public class Aquarium {
        public void observeFish(Fish fish) {
        System.out.println("Observing: " + fish.name);
        fish.makeSound();

        if (fish instanceof Goldfish) {
            ((Goldfish) fish).eatFlakes();
        } else if (fish instanceof Shark) {
            ((Shark) fish).hunt();
        } else if (fish instanceof Clownfish) {
            ((Clownfish) fish).hideInCoral();
        }
        System.out.println();
    }
}
