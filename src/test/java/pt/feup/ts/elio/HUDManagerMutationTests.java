package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.arena.HUDManager;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Hero;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class HUDManagerMutationTests {
    @Test
    void updatingHitboxesAlsoUpdatesTheResourceHitbox() {
        Arena arena = mock(Arena.class);
        Gunman hero = mock(Gunman.class);
        when(hero.getType()).thenReturn(Hero.HeroType.GUNMAN);
        when(arena.getHero()).thenReturn(hero);

        new HUDManager(arena).updateBarHitboxes();

        verify(hero).updateResourceHitbox();
    }
}
