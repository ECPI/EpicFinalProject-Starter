
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class E_Bug extends Enemy { 
    public E_Bug (int level)
    {   
        super("Bug",10, level);
        damage = 15;
    }
}