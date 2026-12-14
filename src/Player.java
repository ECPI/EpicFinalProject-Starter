import java.util.ArrayList;
import java.util.Scanner;
/**
 * Represents the player in the game.
 *
 * Student Notes:
 * - You will expand this class over time.
 * - Add more fields later such as health, score, inventory, gold, energy, or rank.
 * - Keep fields private and use getters/setters where appropriate.
 */
public class Player extends Character{ 

    private String name;
    private ClassType playerClass;
    private int level;
    private GameMode gameMode;
    private ArrayList<Item> invetory;
    private int health;
    private int maxHealth;
    /**
     * Creates a player with a name and default starting values.
     *
     * @param name the player's name
     */
    public Player(String name) {
        super(name,0, 1);
        this.name = name;
        this.level = 1;
        this.gameMode = null;
        this.invetory = new ArrayList<Item>();
    }

    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public ClassType getPlayerClass() {
        return playerClass;
    }

    public ArrayList<Item> getInvetory() {
        return invetory;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

   
    public void setGameMode(GameMode gameMode) {
        this.gameMode = gameMode;
    }
}
