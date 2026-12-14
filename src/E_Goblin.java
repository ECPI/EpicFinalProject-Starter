
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class E_Goblin extends Enemy { 
    public E_Goblin (int level)
    {   
        super("Goblin",15, level);
        name = "Goblin";
        damage = 10;
    }
}