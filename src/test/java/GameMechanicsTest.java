import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameMechanicsTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game(42L);
    }

    // --- тесты на корабли и выстрелы ---

    @Test
    public void testShootMiss() {
        // пустая клетка
        MoveResult result = game.shoot(5, 5);
        assertEquals(MoveResult.MISS, result, "Выстрел в пустую клетку должен быть промахом");
    }

    @Test
    public void testShootHitNotSunk() {
        // корабль размер 2
        Ship bigShip = new Ship(2) {
            @Override
            public String getTypeName() { return "Тестовый крейсер"; }
        };
        game.getPlayer2Board().placeShip(bigShip, 0, 0);
        game.getPlayer2Board().placeShip(new Minesweeper(), 0, 1);
        MoveResult result1 = game.shoot(0, 0);
        assertEquals(MoveResult.HIT, result1, "Первое попадание в 2-палубный корабль — это HIT, не SUNK");
    }

    @Test
    public void testShootSunk() {
        // подлодка тонет с 1 раза
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        MoveResult result = game.shoot(0, 0);
        assertEquals(MoveResult.SUNK, result, "Попадание в 1-палубный корабль — это SUNK");
    }

    @Test
    public void testShootAlreadyShot() {
        game.shoot(5, 5); // Первый выстрел
        MoveResult result = game.shoot(5, 5); // Второй выстрел туда же
        assertEquals(MoveResult.ALREADY_SHOT, result, "Нельзя стрелять дважды в одну клетку");
    }

    @Test
    public void testShootMine() {
        game.getPlayer2Board().placeMine(3, 3);
        MoveResult result = game.shoot(3, 3);
        assertEquals(MoveResult.MINE_EXPLODED, result, "Попадание на мину должно возвращать MINE_EXPLODED");
    }

    @Test
    public void testMineCanOnlyExplodeOnce() {
        game.getPlayer2Board().placeMine(3, 3);
        game.shoot(3, 3); // Взорвали
        MoveResult result = game.shoot(3, 3); // Пытаемся еще раз
        assertEquals(MoveResult.ALREADY_SHOT, result, "Мина исчезает после взрыва, клетка считается обстрелянной");
    }

    // --- тесты на смену хъода ---

    @Test
    public void testInitialTurn() {
        assertTrue(game.isPlayer1Turn(), "Игра начинается с хода первого игрока");
    }

    @Test
    public void testSwitchTurn() {
        game.switchTurn();
        assertFalse(game.isPlayer1Turn(), "После смены хода наступает ход второго игрока");
    }

    @Test
    public void testSwitchTurnTwice() {
        game.switchTurn();
        game.switchTurn();
        assertTrue(game.isPlayer1Turn(), "Двойная смена хода возвращает к первому игроку");
    }

    @Test
    public void testPlayerTurnDoesNotAffectBoard() {
        // стреляем за игрока 1
        game.shoot(0, 0);
        game.switchTurn();
        // стреляем за игрока 2
        game.shoot(0, 0);
        assertTrue(game.getPlayer1Board().getCell(0, 0).isShot(), "Поле 1 должно быть обстреляно");
        assertTrue(game.getPlayer2Board().getCell(0, 0).isShot(), "Поле 2 должно быть обстреляно");
    }

    // --- тесты на условия победы ---

    @Test
    public void testGameNotOverInitially() {
        game.getPlayer1Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        assertFalse(game.isGameOver(), "В начале игры нет победителя");
    }

    @Test
    public void testGameOverWhenAllPlayer2ShipsSunk() {
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        game.shoot(0, 0); // Топим подлодку игрока 2
        assertTrue(game.isGameOver(), "Игра окончена, если у игрока 2 не осталось кораблей");
    }

    @Test
    public void testGameOverWhenAllPlayer1ShipsSunk() {
        game.getPlayer1Board().placeShip(new Submarine(), 0, 0);
        game.switchTurn(); // Передаем ход игроку 2
        game.shoot(0, 0); // Топим подлодку игрока 1
        assertTrue(game.isGameOver(), "Игра окончена, если у игрока 1 не осталось кораблей");
    }

    @Test
    public void testGameNotOverWithOneAliveShip() {
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer2Board().placeShip(new Minesweeper(), 1, 0);
        game.shoot(0, 0); // Топим один
        assertFalse(game.isGameOver(), "Игра продолжается, если есть хотя бы один живой корабль");
    }

    @Test
    public void testEmptyBoardIsDefeated() {
        // у 2 игрока нет кораблей
        assertTrue(game.getPlayer2Board().Defeated(), "Игрок без кораблей считается проигравшим");
    }
}