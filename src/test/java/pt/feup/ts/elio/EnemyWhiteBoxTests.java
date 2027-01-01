package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class EnemyWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({"CRAWLER, 120, 1.1", "BRUISER, 90, 1.25", "RUNNER, 60, 1.8", "BOSS, 500, 1.0"})
    void eachTypeHasItsHealthAndSpeed(Enemy.EnemyType type, int maxHp, double speed) {
        Enemy enemy = EnemyFactory.createEnemy(type, new Position(5, 5), 0);

        assertEquals(maxHp, enemy.getMaxHP(), "max hp");
        assertEquals(maxHp, enemy.getHP(), "hp");
        assertEquals(speed, enemy.getSpeed(), "speed");
    }

    @Test
    void enemyWithNoHpIsDead() {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.RUNNER, new Position(5, 5), 0);
        enemy.loseHP(enemy.getMaxHP());
        assertTrue(enemy.isDead(), "dead");
    }

    @Test
    void enemyWithOneHpIsAlive() {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.RUNNER, new Position(5, 5), 0);
        enemy.setHP(1);
        assertFalse(enemy.isDead(), "alive");
    }

    @Test
    void adjacentRunnerMovesOntoHero() {
        Enemy enemy = EnemyFactory.createEnemy(Enemy.EnemyType.RUNNER, new Position(5, 5), 0);
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(arena.getHero()).thenReturn(hero);
        when(hero.getPosition()).thenReturn(new Position(6, 5));
        assertEquals(new Position(6, 5), enemy.move(arena), "move");
    }
}
