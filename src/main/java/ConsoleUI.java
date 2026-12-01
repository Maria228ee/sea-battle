import java.util.Scanner;

public class ConsoleUI {
    private final Game game;
    private final Scanner scanner;

    public ConsoleUI(Game game) {
        this.game = game;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== МОРСКОЙ БОЙ ===");
        game.getPlayer1Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer1Board().placeShip(new Minesweeper(), 1, 0);
        game.getPlayer1Board().placeMine(2, 2);

        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer2Board().placeShip(new Minesweeper(), 1, 0);
        game.getPlayer2Board().placeMine(2, 2);

        while (!game.isGameOver()) {
            System.out.println("\nХод игрока: " + (game.isPlayer1Turn() ? "1" : "2"));
            System.out.print("Введите координаты (строка столбец): ");
            int r = scanner.nextInt() - 1;
            int c = scanner.nextInt() - 1;

            if (r < 0 || r >= Board.SIZE || c < 0 || c >= Board.SIZE) {
                System.out.println("Ошибка: координаты вне поля!");
                continue;
            }

            MoveResult result = game.shoot(r, c);

            switch (result) {
                case MISS -> System.out.println("Мимо!");
                case HIT -> System.out.println("Попадание!");
                case SUNK -> System.out.println("Корабль потоплен!");
                case MINE_EXPLODED -> System.out.println("Взрыв на мине! Ход переходит.");
                case ALREADY_SHOT -> {
                    System.out.println("Сюда уже стреляли!");
                    continue; // Ход не переходит
                }
            }

            game.switchTurn();
        }

        System.out.println("\n=== ИГРА ОКОНЧЕНА ===");
        System.out.println("Победил игрок: " + (game.getPlayer1Board().Defeated() ? "2" : "1"));
    }
}