
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class I_SpaceGun extends Weapon { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public I_SpaceGun()
    {
        super("Space gun");
        damage = 20;
        missChance = 40;
        critChance = 0;
    }
    @Override 
    public void attackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " blasts a space laser on the " + enemyName + " and deals " + damage + " damage!");
    }
    @Override 
    public void critActtackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " blasts a laser right on the " + enemyName + "'s fore head' and deals " + damage + " critical damage!");
    }
    @Override
    public void missMessage(String enemyName) {
        System.out.println(Main.getPlayer().getName() + " blasted the laser to far and missed the  " + enemyName + "!");
    }
}
