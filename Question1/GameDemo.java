package Question1;

public class GameDemo {
    public static void main(String[] args) {
        Player p1 = new Player("Hero", 10, 20, 100, 3);
        Monster m1 = new Monster("Goblin", 15, 25, 50, 2, "Green");

        System.out.println(m1.MakeNoise());


        m1.TakeDamage(30);
        m1.TakeDamage(25);

        p1.TakeDamage(50);
        p1.TakeDamage(60);
    }
}

