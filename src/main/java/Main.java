public class Main {
    public static void main(String[] args) {
        Game game = new Game(42L);
        ConsoleUI ui = new ConsoleUI(game);
        ui.start();
    }
}