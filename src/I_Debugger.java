
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class I_Debugger extends Weapon { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public I_Debugger()
    {
        super("De bugger");
        damage = 7;
        missChance = 0;
        critChance = 50;
    }
    @Override 
    public void attackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casts a debugging spell on the " + enemyName + " and deals " + damage + " damage!");
    }
    @Override 
    public void critActtackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casts a lucky head-shoting debugging spell on the " + enemyName + " and deals " + damage + " critical damage!");
    }
    @Override
    public void missMessage(String enemyName) {
        System.out.println(Main.getPlayer().getName() + " casted the debugging spell to far and missed the  " + enemyName + "!");
    }
}
