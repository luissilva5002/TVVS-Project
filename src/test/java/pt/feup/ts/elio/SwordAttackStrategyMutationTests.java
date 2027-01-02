package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.SwordAttackStrategy;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class SwordAttackStrategyMutationTests {
    private final Arena arena = mock(Arena.class);
    private final Warrior hero = mock(Warrior.class);

    private void attackAt(long now, long lastAttack) {
        when(arena.getTimePlayed()).thenReturn(now);
        when(hero.getLastAttackTime()).thenReturn(lastAttack);
        when(hero.getDirection()).thenReturn(Hero.Direction.UP);
        when(hero.getPosition()).thenReturn(new Position(5, 5));
        new SwordAttackStrategy().attack(hero, arena);
    }

    @Test
    void noSwingBeforeTheCooldownFromTheStart() {
        attackAt(400, 0);

        verify(hero, never()).setLastAttackTime(400);
    }

    @Test
    void noSwingShortlyAfterTheLastOne() {
        attackAt(1000, 800);

        verify(hero, never()).setLastAttackTime(1000);
    }

    @Test
    void swingRecordsTheAttackTime() {
        attackAt(1000, 0);

        verify(hero).setLastAttackTime(1000);
    }
}
