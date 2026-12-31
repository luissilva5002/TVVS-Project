package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.movingStrategies.ChaseHeroStrategy;
import pt.feup.ts.elio.model.movingStrategies.RandomStrategy;
import pt.feup.ts.elio.model.movingStrategies.RoamToCenterStrategy;
import pt.feup.ts.elio.model.movingStrategies.SmartStrategy;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class BlackBoxTests {

    // ECP on type (4 classes) and BVA on wave around zero (-1, 0, 1)
    @ParameterizedTest
    @CsvSource({
            "CRAWLER, -1, 25, 100",
            "CRAWLER,  0, 30, 120",
            "CRAWLER,  1, 36, 144",
            "BRUISER, -1, 16,  83",
            "BRUISER,  0, 20, 100",
            "BRUISER,  1, 24, 120",
            "RUNNER,  -1,  8,  66",
            "RUNNER,   0, 10,  80",
            "RUNNER,   1, 12,  96",
            "BOSS,    -1, 66, 250",
            "BOSS,     0, 80, 300",
            "BOSS,     1, 96, 360"
    })
    void createEnemyScalesStatsByWave(Enemy.EnemyType type, int wave, int damage, int xpReward) {
        Enemy enemy = EnemyFactory.createEnemy(type, 5, 7, wave);

        assertEquals(type, enemy.getType(), "type");
        assertEquals(damage, enemy.getDamage(), "damage");
        assertEquals(xpReward, enemy.getXpReward(), "xp reward");
    }

    // BVA on wave at the ends of the int range
    @ParameterizedTest
    @CsvSource({
            "-2147483648, 0, 0",
            " 2147483647, 2147483647, 2147483647"
    })
    void createEnemyHandlesExtremeWaves(int wave, int damage, int xpReward) {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.CRAWLER, 5, 7, wave);

        assertEquals(damage, enemy.getDamage(), "damage");
        assertEquals(xpReward, enemy.getXpReward(), "xp reward");
    }

    // ECP and BVA on x and y: negative, zero, positive and the int limits
    @ParameterizedTest
    @CsvSource({
            "-2147483648, 2147483647",
            "-1, 1",
            "0, 0",
            "1, -1",
            "2147483647, -2147483648"
    })
    void createEnemyPlacesEnemyAtCoordinates(int x, int y) {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.RUNNER, x, y, 1);

        assertEquals(new Position(x, y), enemy.getPosition(), "position");
    }

    // SmartStrategy.move: BVA on the hero distance (10) and the center distance (10 on x, 7 on y)
    @ParameterizedTest
    @CsvSource({
            // enemy x, y, hero x, y, arena width, height, expected behaviour
            // hero rule, enemy far from the center
            " 30, 20, 30, 20, 200, 100, CHASE",
            " 30, 20, 20, 20, 200, 100, CHASE",
            " 30, 20, 19, 20, 200, 100, ROAM",
            " 30, 20, 40, 20, 200, 100, CHASE",
            " 30, 20, 41, 20, 200, 100, ROAM",
            " 30, 20, 30, 10, 200, 100, CHASE",
            " 30, 20, 30,  9, 200, 100, ROAM",
            " 30, 20, 30, 30, 200, 100, CHASE",
            " 30, 20, 30, 31, 200, 100, ROAM",
            " 30, 20, 20, 10, 200, 100, CHASE",
            // center rule, hero far away
            "100, 50,  0,  0, 200, 100, RANDOM",
            "110, 50,  0,  0, 200, 100, RANDOM",
            "111, 50,  0,  0, 200, 100, ROAM",
            " 90, 50,  0,  0, 200, 100, RANDOM",
            " 89, 50,  0,  0, 200, 100, ROAM",
            "100, 57,  0,  0, 200, 100, RANDOM",
            "100, 58,  0,  0, 200, 100, ROAM",
            "100, 43,  0,  0, 200, 100, RANDOM",
            "100, 42,  0,  0, 200, 100, ROAM",
            // both rules true: the hero rule wins
            "100, 50, 95, 50, 200, 100, CHASE",
            // odd arena size: the center is truncated to (50, 25)
            " 61, 25,  0,  0, 101,  51, ROAM",
            " 50, 33,  0,  0, 101,  51, ROAM"
    })
    void smartStrategyChoosesBehaviour(int enemyX, int enemyY, int heroX, int heroY,
                                       int width, int height, String behaviour) {
        Enemy enemy = mock(Enemy.class);
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(enemy.getPosition()).thenReturn(new Position(enemyX, enemyY));
        when(hero.getPosition()).thenReturn(new Position(heroX, heroY));
        when(arena.getHero()).thenReturn(hero);
        when(arena.getWidth()).thenReturn(width);
        when(arena.getHeight()).thenReturn(height);

        RandomStrategy random = mock(RandomStrategy.class);
        ChaseHeroStrategy chase = mock(ChaseHeroStrategy.class);
        RoamToCenterStrategy roam = mock(RoamToCenterStrategy.class);
        Map<String, Position> results = Map.of(
                "CHASE", new Position(1, 1),
                "RANDOM", new Position(2, 2),
                "ROAM", new Position(3, 3));
        when(chase.move(enemy, arena)).thenReturn(results.get("CHASE"));
        when(random.move(enemy, arena)).thenReturn(results.get("RANDOM"));
        when(roam.move(enemy, arena)).thenReturn(results.get("ROAM"));

        Position next = new SmartStrategy(random, chase, roam).move(enemy, arena);

        assertEquals(results.get(behaviour), next, behaviour);
    }
}
