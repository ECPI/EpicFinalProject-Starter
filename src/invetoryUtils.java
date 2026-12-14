import java.util.ArrayList;

public class invetoryUtils {
    private static int MAXSTACK = 5;
     /**
     * Adds an item to the player's invetory
     */
    public static  void addItemToInvetory(Item itemName, int amount)
    {
        ArrayList<Item> inv = Main.getPlayer().getInvetory();
        int itemsToAddLeft = amount;
        if (Main.getPlayer().getInvetory().size() > 0)
        {
            for (int i = 0; i < inv.size(); i ++)
            {
                if (inv.get(i).name.equals(itemName.name))
                {
                    if (inv.get(i).amount + itemsToAddLeft > MAXSTACK)
                    {
                        itemsToAddLeft = itemsToAddLeft - (MAXSTACK - inv.get(i).amount);
                        Item change = inv.get(i);
                        change.amount = MAXSTACK;
                        inv.set(i, change);
                        if (itemsToAddLeft <= 0)
                            break;
                    }
                    else
                    {
                        Item change = inv.get(i);
                        change.amount+= itemsToAddLeft;
                        inv.set(i, change);
                        itemsToAddLeft = 0;
                        break;
                    }
                }
            }
        }
        if (itemsToAddLeft == amount)
        {
            while (itemsToAddLeft > 0) {
                Item add = itemName;
                if (itemsToAddLeft > MAXSTACK)
                {
                    add.amount = MAXSTACK;
                    itemsToAddLeft = itemsToAddLeft - MAXSTACK;
                }
                else
                {
                    add.amount = itemsToAddLeft;
                    itemsToAddLeft = 0;
                }
                Main.getPlayer().getInvetory().add(add);
            }
        }
    }
     /**
     * checks the player's invetory to remove items with negative amounts
     */
    public static void refreshInvetory()
    {
        ArrayList<Item> inv = Main.getPlayer().getInvetory();
        for (int i = 0; i < inv.size(); i ++)
        {
            if (inv.get(i).amount <= 0)
            {
                inv.remove(i);
                if (i - 1 >= 0 && inv.size() > 0)
                    i = i -1;
            }
        }
    }
}
