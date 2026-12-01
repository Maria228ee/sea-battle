import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FullFlowTest {
    private Game game;

    @BeforeEach
    public void setUp() {
        game = new Game(100L);
    }

    @Test
    public void testReproducibilityWithSeed() {
        int[] shot1 = game.botShoot();
        Game game2 = new Game(100L);
        int[] shot2 = game2.botShoot();

        assertArrayEquals(shot1, shot2, "Одинаковый seed должен давать одинаковые случайные выстрелы");
    }

    @Test
    public void testReproducibilityDifferentSeeds() {
        Game game1 = new Game(100L);
        Game game2 = new Game(200L);

        int[] shot1 = game1.botShoot();
        int[] shot2 = game2.botShoot();

        assertFalse(shot1[0] == shot2[0] && shot1[1] == shot2[1], "Разные seeds обычно дают разные выстрелы");
    }

    @Test
    public void testBotShootWithinBounds() {
        for (int i = 0; i < 100; i++) {
            int[] shot = game.botShoot();
            assertTrue(shot[0] >= 0 && shot[0] < Board.SIZE, "Строка в пределах поля");
            assertTrue(shot[1] >= 0 && shot[1] < Board.SIZE, "Столбец в пределах поля");
        }
    }

    @Test
    public void testFullGamePlayer1Wins() {
        // игрок 1 топит все корабли игрока 2
        game.getPlayer1Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);
        game.getPlayer2Board().placeShip(new Minesweeper(), 1, 0);
        game.shoot(0, 0);
        game.shoot(1, 0);

        assertTrue(game.isGameOver(), "Игра должна завершиться");
        assertTrue(game.getPlayer2Board().Defeated(), "Игрок 2 проиграл");
        assertFalse(game.getPlayer1Board().Defeated(), "Игрок 1 победил");
    }

    @Test
    public void testFullGamePlayer2Wins() {
        game.getPlayer1Board().placeShip(new Submarine(), 2, 2);
        game.getPlayer2Board().placeShip(new Submarine(), 0, 0);

        game.switchTurn();

        game.shoot(2, 2); // игрок 2 топит корабль Игрока 1

        assertTrue(game.isGameOver(), "Игра должна завершиться");
        assertTrue(game.getPlayer1Board().Defeated(), "Игрок 1 проиграл");
        assertFalse(game.getPlayer2Board().Defeated(), "Игрок 2 победил");
    }
}