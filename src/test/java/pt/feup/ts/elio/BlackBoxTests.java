package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
