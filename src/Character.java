/**
 * Represents a character in the game.
 *
 * Programmers will expand this class in later weeks.
 */
public class Character {

    protected String name;
    protected int level;
    protected  int maxHealthPoints;
    protected boolean ded;
    protected int health;
    protected int maxHealth;

    public Character(String name,int maxHealthPoints, int level) {
        this.name = name;
        this.maxHealthPoints = (int)((double)maxHealthPoints * (1 + (level * 0.5)));
        this.health = this.maxHealthPoints;
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public int getlevel() {
        return level;
    }

    public void takeHealth(int amount) {
        this.health = health - amount;
        if (health < 0)
        {
            health = 0;
            ded = true;
        }
    }

    public void setlevel(int level) {
        this.level = level;
    }
     public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }
    public void setMaxHealth(int maxHealth)
    {
        this.maxHealth = maxHealth;
        this.health = maxHealth;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    public String getSummary() {
        return "Character: " + name + " | Power: " + level;
    }
    public int attack(Character characterAttacking,Weapon weaponUsing)
    {
        return  attackCharacter(characterAttacking, weaponUsing, this);
    }
    public int attack(Character characterAttacking,Enemy enemyThatIsAttacking)
    {
        return  attackCharacter(characterAttacking, null, enemyThatIsAttacking);
    }
    private int attackCharacter(Character characterAttacking,Weapon weaponUsing, Character enemyThatIsAttacking)
    {
        int damageDealt = 0;
        boolean critHit = false;
      
        if (weaponUsing != null)
        {
            damageDealt = (int)((double)weaponUsing.getDamage() * (0.8 + (Math.random() * 0.4)));
            if (Math.random() * 100 < weaponUsing.critChance) 
            {
                critHit = true;
                damageDealt = damageDealt * 2;
            }
        }
        else
            damageDealt = (int)((double) ((Enemy)enemyThatIsAttacking).getDamage() * (0.8 + (Math.random() * 0.4)));
        if (weaponUsing != null && Math.random() * 100 > weaponUsing.getMissChance() || weaponUsing == null)
        {
            //Hits
            characterAttacking.takeHealth(damageDealt);
            if (characterAttacking.getHealth() > 0)
            {
                if (weaponUsing != null)
                {
                    if (critHit)
                        weaponUsing.critActtackMessage(damageDealt, characterAttacking.getName());
                    else
                        weaponUsing.attackMessage(damageDealt, characterAttacking.getName());
                }
                else
                    System.out.println(enemyThatIsAttacking.getName() + " does " + damageDealt + " damage to " + characterAttacking.getName() + "");
            }
            else
            {
                //Ded
                System.out.println(enemyThatIsAttacking.getName() + " does " + damageDealt + " damage and defeats " + characterAttacking.getName() + "!");
                if (characterAttacking.getClass() == Player.class)
                {
                    Main.getGame().lose("You have been defeated!");
                }
            }
        }
        else
        {
            System.out.println("mids");
            //Miss
            if (weaponUsing != null)
                weaponUsing.missMessage(characterAttacking.getName());
        }
        return  damageDealt;
    }
}
