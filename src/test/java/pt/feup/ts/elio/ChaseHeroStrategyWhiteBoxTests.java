package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.List;
import java.util.stream.Stream;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.movingStrategies.ChaseHeroStrategy;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ChaseHeroStrategyWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "5, 5, 9, 9, 6, 5, 5, 6",
            "5, 5, 1, 1, 4, 5, 5, 4",
            "5, 5, 6, 6, 6, 5, 5, 6",
            "5, 5, 6, 9, 6, 5, 5, 6",
            "5, 5, 9, 6, 6, 5, 5, 6"
    })
    void stepsOneCellTowardsTarget(int x, int y, int targetX, int targetY, int x1, int y1, int x2, int y2) {
        Enemy enemy = mock(Enemy.class);
        Arena arena = mock(Arena.class);
        when(enemy.getPosition()).thenReturn(new Position(x, y));
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(targetX, targetY));
        ChaseHeroStrategy strategy = new ChaseHeroStrategy();

        List<Position> moves = Stream.generate(() -> strategy.move(enemy, arena)).limit(100).toList();

        List<Position> expected = List.of(new Position(x1, y1), new Position(x2, y2));
        assertTrue(expected.stream().allMatch(moves::contains), "both directions happen");
        assertTrue(moves.stream().allMatch(expected::contains), "no other move");
    }

    @ParameterizedTest
    @CsvSource({"6, 5", "4, 5", "5, 6", "5, 4"})
    void adjacentHeroIsAttacked(int heroX, int heroY) {
        Enemy enemy = mock(Enemy.class);
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(enemy.getPosition()).thenReturn(new Position(5, 5));
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(heroX, heroY));

        Position next = new ChaseHeroStrategy().move(enemy, arena);

        assertEquals(new Position(heroX, heroY), next, "move onto hero");
    }
}
