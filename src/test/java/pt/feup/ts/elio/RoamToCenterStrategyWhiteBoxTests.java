package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import java.util.stream.Stream;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.movingStrategies.RoamToCenterStrategy;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class RoamToCenterStrategyWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "15, 8, 10, 5, 14, 8, 15, 7",
            "2, 1, 10, 5, 3, 1, 2, 2",
            "10, 5, 10, 5, 11, 5, 10, 6"
    })
    void stepsOneCellTowardsTarget(int x, int y, int targetX, int targetY, int x1, int y1, int x2, int y2) {
        Enemy enemy = mock(Enemy.class);
        Arena arena = mock(Arena.class);
        when(enemy.getPosition()).thenReturn(new Position(x, y));
        when(arena.getWidth()).thenReturn(targetX * 2);
        when(arena.getHeight()).thenReturn(targetY * 2);
        RoamToCenterStrategy strategy = new RoamToCenterStrategy();

        List<Position> moves = Stream.generate(() -> strategy.move(enemy, arena)).limit(100).toList();

        List<Position> expected = List.of(new Position(x1, y1), new Position(x2, y2));
        assertTrue(expected.stream().allMatch(moves::contains), "both directions happen");
        assertTrue(moves.stream().allMatch(expected::contains), "no other move");
    }
}
