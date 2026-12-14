/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class I_stoneSword extends Weapon { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public I_stoneSword()
    {
        super("Stone sword");
        damage = 12;
    }
    @Override 
    public void attackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " swings a mighy stone sword on " + enemyName + " dealing " + damage + " damage!");
    }
    @Override 
    public void missMessage(String enemyName) {
        System.out.println(Main.getPlayer().getName() + " didnt quite swing the stone sword right and missed the  " + enemyName + "!");
    }
}

