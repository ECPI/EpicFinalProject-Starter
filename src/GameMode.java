/**
 * Defines the available themes for the final project.
 */
public enum GameMode {
    FANTASY_DUNGEON("Fantasy Dungeon"),
    CYBER_HACKER("Cyber Hacker"),
    SPACE_EXPLORER("Space Explorer");

    private final String displayName;

    GameMode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static int[] getMonsterCountInfo(GameMode displayName) {
        int[] count = new int[2];
        if (displayName == GameMode.FANTASY_DUNGEON) {
            count[0] = 3;
            count[1] = 5;
        } else if (displayName == GameMode.SPACE_EXPLORER) {
            count[0] = 5;
            count[1] = 6;
        }  else if (displayName == GameMode.CYBER_HACKER) {
            count[0] = 6;
            count[1] = 8;
        } else {
            System.err.println(displayName.name() + " is not a valid input for getMonsterCountInfo()");
        }
        return count; 
    }
    public static int getAMonsterCount(GameMode displayName) {
        if (displayName == GameMode.FANTASY_DUNGEON)
        {
            return (int)(4 + (Math.random() * 2));
        } else  if (displayName == GameMode.SPACE_EXPLORER)
        {
            return (int)(6 + (Math.random() * 2));
        }  else if (displayName == GameMode.CYBER_HACKER)
        {
            return (int)(8 + (Math.random() * 2));
        } else {
            System.err.println(displayName.name() + " is not a valid input for getAMonsterCount()");
            return 0;
        }
    }
}
