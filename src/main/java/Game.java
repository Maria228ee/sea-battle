import java.util.Random;

public class Game {
    private final Board player1Board;
    private final Board player2Board;
    private boolean Player1Turn;
    private final Random random; // Генератор с зерном!

    public Game(long seed) {
        this.player1Board = new Board();
        this.player2Board = new Board();
        this.Player1Turn = true;
        this.random = new Random(seed); // Воспроизводимость
    }

    public boolean isPlayer1Turn() { return Player1Turn; }
    public Board getPlayer1Board() { return player1Board; }
    public Board getPlayer2Board() { return player2Board; }

    public MoveResult shoot(int row, int col) {
        Board targetBoard = Player1Turn ? player2Board : player1Board;
        Cell cell = targetBoard.getCell(row, col);

        if (cell.isShot()) {
            return MoveResult.ALREADY_SHOT;
        }

        cell.setShot(true);

        if (cell.isMine()) {
            return MoveResult.MINE_EXPLODED;
        }

        if (cell.getShip() != null) {
            Ship ship = cell.getShip();
            ship.hit();
            if (ship.isSunk()) {
                return MoveResult.SUNK;
            }
            return MoveResult.HIT;
        }

        return MoveResult.MISS;
    }

    public void switchTurn() {
        Player1Turn = !Player1Turn;
    }

    public boolean isGameOver() {
        return player1Board.Defeated() || player2Board.Defeated();
    }

    public int[] botShoot() {
        return new int[]{random.nextInt(Board.SIZE), random.nextInt(Board.SIZE)};
    }
}