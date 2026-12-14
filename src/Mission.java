import java.util.ArrayList;

/**
 * Represents a mission or quest in the game.
 */
public class Mission {

    private GameMode gameMode;
    private boolean completed;
    private GameMode theme;
    private ArrayList<Enemy> Enemies;
    private int evades;

    public Mission(GameMode gameMode) {
        this.gameMode = gameMode;
        this.completed = false;
        this.Enemies = new ArrayList<>();
        if (gameMode == GameMode.FANTASY_DUNGEON)
        {
            for (int i = 0; i < + GameMode.getAMonsterCount(gameMode);i++)
            {
                Enemy enemie = null;
                if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_Goblin(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                } 
                else if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_Goblin(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                else
                {
                    enemie = new E_Goblin(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                Enemies.add(enemie);
            }
        }
        if (gameMode == GameMode.CYBER_HACKER)
        {
            for (int i = 0; i < + GameMode.getAMonsterCount(gameMode);i++)
            {
                Enemy enemie = null;
                if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_Bug(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                } 
                else if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_Bug(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                else
                {
                    enemie = new E_Bug(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                Enemies.add(enemie);
            }
        }
        if (gameMode == GameMode.SPACE_EXPLORER)
        {
            for (int i = 0; i < + GameMode.getAMonsterCount(gameMode);i++)
            {
                Enemy enemie = null;
                if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_SpaceAlien(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                } 
                else if (Math.random() < (0.9 - (i * 0.2))) 
                {
                    enemie = new E_SpaceAlien(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                else
                {
                    enemie = new E_SpaceAlien(1 + (int)(i * (0.2 + (Math.random() * 0.5))));
                }
                Enemies.add(enemie);
            }
        }
    }
    public void reward()
    {
        Weapon reward = null;
        if (gameMode == GameMode.FANTASY_DUNGEON)
            reward = new I_stoneSword();
        if (gameMode == GameMode.CYBER_HACKER)
            reward = new I_Debugger();
        if (gameMode == GameMode.SPACE_EXPLORER)
            reward = new I_SpaceGun();
        if (reward.getMissChance() == 0)
            System.out.println("Reward: " + reward.getName() + ",   damage: " + reward.getDamage());
        else
            System.out.println("Reward: " + reward.getName() + ",   damage: " + reward.getDamage() + " miss chance: " + reward.getMissChance());
     invetoryUtils.addItemToInvetory(reward, 1);
    }
    public GameMode getGameMode() {
        return gameMode;
    }

    public boolean isCompleted() {
        return completed;
    }

    public ArrayList<Enemy> getEnemies() {
        return Enemies;
    }

    public int getEvades() {
        return evades;
    }
    public void evade()
    {
        evades++;
    }
    public void completeMission() {
        completed = true;
    }

    public GameMode getGameTheme()
    {
        return theme;
    }
    public void setGameTheme(GameMode themeSet)
    {
        theme = themeSet;
    }
}
