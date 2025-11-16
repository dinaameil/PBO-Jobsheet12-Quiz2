public class Monster extends DamageableObject {
    private int ThreatLevel;
    private String Color;

    public Monster(String name, int maxHealth, int threat) {
        super(maxHealth);
        this.Name = name;
        this.ThreatLevel = threat;
    }

    public String MakeNoise() {
        return "krek krek krek";
    }

    @Override
    public void OnKilled() {
        System.out.println(Name + " telah dikalahkan!");
        Despawn();
    }
}