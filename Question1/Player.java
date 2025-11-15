package Question1;

class Player extends DamageableObject {
    int Score;
    int LivesRemaining;

    public Player(String name, int posX, int posY, int maxHealth, int lives) {
        super(name, posX, posY, maxHealth);
        this.Score = 0;
        this.LivesRemaining = lives;
    }

    @Override
    public void OnKilled() {
        LivesRemaining--;
        System.out.println(Name + " has been killed! Lives remaining: " + LivesRemaining);
        if (LivesRemaining <= 0) {
            Despawn();
        }
    }
}