public class Demo {
    public static void main(String[] args) {
        Player player = new Player("Hero", 100, 3);
        player.PosX = 0;
        player.PosY = 0;

        Monster monster = new Monster("Goblin", 30, 1);
        monster.PosX = 10;
        monster.PosY = 5;

        System.out.println("--- Pertarungan Dimulai ---");
        System.out.println(monster.Name + " mengeluarkan suara: " + monster.MakeNoise());

        System.out.println(player.Name + " menyerang " + monster.Name);
        monster.TakeDamage(20);
        monster.TakeDamage(15); 

        if (monster.IsDead()) {
            player.addScore(50);
        }

        System.out.println("\n--- Monster Lain Datang ---");
        Monster boss = new Monster("Dragon", 200, 10);
        

        System.out.println(boss.Name + " menyerang " + player.Name);
        player.TakeDamage(40);
        player.TakeDamage(70);
        
        System.out.println("\n--- Player menyerang balik ---");
        player.TakeDamage(-100); 
        System.out.println(player.Name + " menyerang " + boss.Name);
        boss.TakeDamage(250);
    }
}