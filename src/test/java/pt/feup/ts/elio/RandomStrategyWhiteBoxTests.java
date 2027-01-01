package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Random;
import org.junit.jupiter.api.AfterEach;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.movingStrategies.RandomStrategy;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RandomStrategyWhiteBoxTests {

    @AfterEach
    void restoreRandom() {
        RandomStrategy.setRandom(new Random());
    }

    @ParameterizedTest
    @CsvSource({"0, 5, 6", "1, 5, 4", "2, 4, 5", "3, 6, 5"})
    void randomNumberPicksDirection(int roll, int x, int y) {
        RandomStrategy.setRandom(new Random() {
            @Override
            public int nextInt(int bound) {
                return roll;
            }
        });
        Enemy enemy = mock(Enemy.class);
        when(enemy.getPosition()).thenReturn(new Position(5, 5));

        Position next = new RandomStrategy().move(enemy, mock(Arena.class));

        assertEquals(new Position(x, y), next, "move");
    }
}
