/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Item { 

    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    String name = "";
    int amount;
    public Item()
    {
    } 
    public Item(String itemName)
    {
        this.name = itemName;
    } 
    public String getName()
    {
        return name;
    }


    /*public static void promptAttack(Enemy enemy)
    {
        ArrayList<> 
        for (int i = 0; i < Game.invetory.size(); i ++)
        {
            if (Game.invetory.get(i).weaponBehaivour != null)
            {
                Game.invetory.get(i).weaponBehaivour.attack();
                return;
            }
        }
        System.out.println("You curently have no weapons!");
    }*/
}