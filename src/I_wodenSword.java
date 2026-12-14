
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class I_wodenSword extends Weapon { 
    public I_wodenSword()
    {
        super("Wooden Sword");
        damage = 6;
    }
    @Override 
    public void attackMessage(int damage, String enemyName) {
        System.out.println(Main.getPlayer().getName() + " swings a wooden sword on " + enemyName + " dealing " + damage + " damage!");
    }
    @Override 
    public void missMessage(String enemyName) {
        System.out.println(Main.getPlayer().getName() + " didnt quite swing the wooden sword right and missed the  " + enemyName + "!");
    }
}
