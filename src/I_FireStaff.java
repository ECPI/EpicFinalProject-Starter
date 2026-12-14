
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class I_FireStaff extends Weapon { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public I_FireStaff()
    {
        super("Fire staff");
        damage = 8;
        missChance = 10;
        critChance = 40;
    }
    @Override 
    public void attackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casts a fireball on the " + enemyName + " and deals " + damage + " damage!");
    }
    @Override 
    public void critActtackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casts a lucky head-shoting fireball on the " + enemyName + " and deals " + damage + " critical damage!");
    }
    @Override
    public void missMessage(String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casted the fireball to far and missed the  " + enemyName + "!");
    }
}
