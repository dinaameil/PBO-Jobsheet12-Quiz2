public abstract class DamageableObject extends GameObject {
    public int MaxHealth;
    private int Health;

    public DamageableObject(int maxHealth) {
        this.MaxHealth = maxHealth;
        this.Health = maxHealth;
    }

    public int getHealth() {
        return Health;
    }

    public boolean IsDead() {
        return Health <= 0;
    }

    public void TakeDamage(int damage) {
        Health -= damage;
        System.out.println(Name + " menerima " + damage + " damage, sisa health: " + Health);
        
        if (IsDead()) {
            OnKilled(); 
        }
    }

    public abstract void OnKilled();
}