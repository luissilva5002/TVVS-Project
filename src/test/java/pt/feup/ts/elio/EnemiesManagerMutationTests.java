package pt.feup.ts.elio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.EnemiesManager;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.hero.Hero;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class EnemiesManagerMutationTests {
    private Arena arena;
    private EnemiesManager manager;

    @BeforeEach
    void setUp() {
        arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        when(hero.getPosition()).thenReturn(new Position(0, 0));
        when(arena.getHero()).thenReturn(hero);
        manager = new EnemiesManager(arena);
    }

    private Enemy enemy(double speed, double lastMoved) {
        Enemy enemy = mock(Enemy.class);
        when(enemy.getSpeed()).thenReturn(speed);
        when(enemy.getLastMoved()).thenReturn(lastMoved);
        when(enemy.move(arena)).thenReturn(new Position(5, 5));
        manager.addEnemy(enemy);
        return enemy;
    }

    @Test
    void timeSinceTheLastMoveGrowsByTheElapsedSeconds() {
        Enemy enemy = enemy(0.001, 0.25);

        manager.updateEnemies(125);

        verify(enemy).setLastMoved(0.375);
    }

    @Test
    void timerRestartsAfterAMove() {
        Enemy enemy = enemy(1.0, 1.0);

        manager.updateEnemies(0);

        verify(enemy).setLastMoved(0);
    }

    @RepeatedTest(20)
    void enemyOfSpeedTwoAlwaysMovesAfterPointThreeSeconds() {
        Enemy enemy = enemy(2.0, 0.3);

        manager.updateEnemies(0);

        verify(enemy).move(arena);
    }

    @RepeatedTest(50)
    void enemyOfSpeedTwoNeverMovesBeforePointTwoTwoSeconds() {
        Enemy enemy = enemy(2.0, 0.22);

        manager.updateEnemies(0);

        verify(enemy, never()).move(arena);
    }

    @Test
    void enemyMovesWhenTheWaitIsExactlyReached() {
        Enemy enemy = enemy(Double.POSITIVE_INFINITY, 0.0);

        manager.updateEnemies(0);

        verify(enemy).move(arena);
    }
}
