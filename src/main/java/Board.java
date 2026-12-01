import java.util.ArrayList;
import java.util.List;

public class Board {
    public static final int SIZE = 8;
    private final Cell[][] grid;
    private final List<Ship> ships;

    public Board() {
        grid = new Cell[SIZE][SIZE];
        ships = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                grid[i][j] = new Cell();
            }
        }
    }

    public Cell getCell(int r, int c) { return grid[r][c]; }
    public List<Ship> getShips() { return ships; }

    public void placeShip(Ship ship, int row, int col) {
        ship.Horizontal = true;
        for (int i = 0; i < ship.getSize(); i++) {
            grid[row][col + i].setShip(ship);
        }
        ships.add(ship);
    }

    public void placeMine(int row, int col) {
        grid[row][col].setMine(true);
    }

    public boolean Defeated() {
        return ships.stream().allMatch(Ship::isSunk);
    }

    public long countAliveShips() {
        return ships.stream().filter(s -> !s.isSunk()).count();
    }
}
