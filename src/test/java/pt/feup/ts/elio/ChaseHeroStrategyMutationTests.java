package pt.feup.ts.elio;

import java.util.Set;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.movingStrategies.ChaseHeroStrategy;

import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ChaseHeroStrategyMutationTests {
    private static final Position HERO = new Position(5, 5);

    private Position moveFrom(int x, int y) {
        Arena arena = mock(Arena.class);
        Hero hero = mock(Hero.class);
        Enemy enemy = mock(Enemy.class);
        when(hero.getPosition()).thenReturn(HERO);
        when(arena.getHero()).thenReturn(hero);
        when(enemy.getPosition()).thenReturn(new Position(x, y));
        return new ChaseHeroStrategy().move(enemy, arena);
    }

    @RepeatedTest(20)
    void enemyInTheSameColumnStepsRightOrTowardsTheHero() {
        Position next = moveFrom(5, 8);

        assertTrue(Set.of(new Position(6, 8), new Position(5, 7)).contains(next));
    }

    @RepeatedTest(20)
    void enemyInTheSameRowStepsDownOrTowardsTheHero() {
        Position next = moveFrom(8, 5);

        assertTrue(Set.of(new Position(7, 5), new Position(8, 6)).contains(next));
    }

    @Test
    void oneColumnAwayButTwoRowsBelowIsNotAdjacent() {
        assertNotEquals(HERO, moveFrom(6, 7));
    }

    @Test
    void oneRowAwayButTwoColumnsRightIsNotAdjacent() {
        assertNotEquals(HERO, moveFrom(7, 6));
    }
}
