public class Player extends DamageableObject {
    private int Score;
    private int LivesRemaining;

    public Player(String name, int maxHealth, int lives) {
        super(maxHealth); 
        this.Name = name;
        this.LivesRemaining = lives;
        this.Score = 0;
    }

    public void addScore(int amount) {
        this.Score += amount;
        System.out.println("Score Player: " + this.Score);
    }

    @Override
    public void OnKilled() {
        LivesRemaining--;
        System.out.println(Name + " telah dikalahkan! Sisa nyawa: " + LivesRemaining);
        if (LivesRemaining > 0) {
            TakeDamage(-MaxHealth);
            System.out.println(Name + " respawn!");
        } else {
            System.out.println("GAME OVER");
            Despawn();
        }
    }
}