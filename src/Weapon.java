/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Weapon extends Item{ 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    int damage = 0;
    int missChance;
    int critChance;
    //private debuff debuff;
    //private debuffChance;
    public Weapon(String name)
    {
        super(name);
    }
    public int getDamage()
    {
        return damage;
    }
    
    public int getMissChance()
    {
        return missChance;
    }
    public int getCritChance()
    {
        return critChance;
    }
    public void attackMessage(int damage, String enemyName)
    {
        System.out.println(Main.getPlayer().getName() + " uses a " + name + " on a " + enemyName + " and deals " + damage + " damage!");
    }
    public void critActtackMessage(int damage, String enemyName)
    {
        System.out.println(Main.getPlayer().getName() + " uses a " + name + " on a " + enemyName + " and does a critickal hit dealing " + damage + " damage!");
    }
    
    public void missMessage(String enemyName)
    {
        System.out.println(Main.getPlayer().getName() + " misses!");
    }
    public void printStats()
    {
        System.out.print(name + ",  Damage: " + damage);
        if (missChance > 0)
            System.out.print(" Miss chance: " + missChance);
        if (critChance > 0)
            System.out.print(" Critical strike chance: " + critChance);
        System.out.print("\n");
    }
}