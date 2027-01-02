package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.hero.Gunman;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;

class HeroMutationTests {
    @Test
    void negativeDamageNeverAddsShield() {
        Gunman hero = new Gunman(1, 1);

        hero.takeDamage(-5);

        assertEquals(0, hero.getShield());
    }

    @Test
    void zeroDamageDoesNotTouchHitPoints() {
        Gunman hero = spy(new Gunman(1, 1));

        hero.takeDamage(0);

        verify(hero, never()).loseHP(anyInt());
    }

    @Test
    void lastAttackTimeReturnsTheStoredTime() {
        Gunman hero = new Gunman(1, 1);

        hero.setLastAttackTime(500);

        assertEquals(500, hero.getLastAttackTime());
    }
}
