/**
 * Epic Java Final Project Starter
 *
 * Student Notes:
 * - This is the entry point of the program.
 * - Do not remove the main method.
 * - Your program should alwways start here.
 */ 
public class Main {
    private static  Game game;
    private static Player plr;
    public void main(String[] args) {
        game = new Game();
        game.start();
    } 
    public static Game getGame()
    {
        return game;
    }
    public static Player getPlayer()
    {
        return game.getPlayer();
    }
}
