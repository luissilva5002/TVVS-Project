package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.attackStrategies.MagicAttackStrategy;
import pt.feup.ts.elio.model.hero.Mage;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class MagicAttackStrategyMutationTests {
    private final Arena arena = mock(Arena.class);
    private final Mage hero = mock(Mage.class);

    private void attackAt(long now, long lastAttack) {
        when(arena.getTimePlayed()).thenReturn(now);
        when(hero.getLastAttackTime()).thenReturn(lastAttack);
        when(hero.getResource()).thenReturn(5);
        new MagicAttackStrategy().attack(hero, arena);
    }

    @Test
    void noSpellHalfASecondAfterTheStart() {
        attackAt(500, 0);

        verify(hero, never()).decreaseResource();
    }

    @Test
    void noSpellShortlyAfterTheLastOne() {
        attackAt(1000, 800);

        verify(hero, never()).decreaseResource();
    }

    @Test
    void spellSpendsMana() {
        attackAt(1000, 0);

        verify(hero).decreaseResource();
    }

    @Test
    void spellRecordsTheAttackTime() {
        attackAt(1000, 0);

        verify(hero).setLastAttackTime(1000);
    }
}
