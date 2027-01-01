package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Mage;
import pt.feup.ts.elio.model.attackStrategies.MagicAttackStrategy;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.ArgumentMatchers.anyString;

class MagicAttackStrategyWhiteBoxTests {

    @Test
    void shootsAfterCooldown() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(701L);
        Mage hero = new Mage(0, 0);

        new MagicAttackStrategy().attack(hero, arena);

        verify(arena).spawnProjectile(hero.getPosition(), Hero.Direction.NONE, hero.getDamage(), 10f, "#8A2BE2", 15, "●");
    }

    @Test
    void doesNotShootDuringCooldown() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(700L);
        Mage hero = new Mage(0, 0);

        new MagicAttackStrategy().attack(hero, arena);

        verify(arena, never()).spawnProjectile(any(), any(), anyInt(), anyFloat(), anyString(), anyInt(), anyString());
    }

    @Test
    void doesNotShootWhenEmpty() {
        Arena arena = mock(Arena.class);
        when(arena.getTimePlayed()).thenReturn(701L);
        Mage hero = new Mage(0, 0);
        hero.setMana(0);

        new MagicAttackStrategy().attack(hero, arena);

        verify(arena, never()).spawnProjectile(any(), any(), anyInt(), anyFloat(), anyString(), anyInt(), anyString());
    }
}
