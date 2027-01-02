package pt.feup.ts.elio;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.attackStrategies.BulletStrategy;
import pt.feup.ts.elio.model.hero.Gunman;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class BulletStrategyMutationTests {
    private final Arena arena = mock(Arena.class);
    private final Gunman hero = mock(Gunman.class);

    private void attackAt(long now, long lastAttack) {
        when(arena.getTimePlayed()).thenReturn(now);
        when(hero.getLastAttackTime()).thenReturn(lastAttack);
        when(hero.getResource()).thenReturn(5);
        new BulletStrategy().attack(hero, arena);
    }

    @Test
    void noShotDuringTheCooldown() {
        attackAt(1000, 950);

        verify(hero, never()).decreaseResource();
    }

    @Test
    void shotSpendsOneBullet() {
        attackAt(1000, 500);

        verify(hero).decreaseResource();
    }

    @Test
    void shotRecordsTheAttackTime() {
        attackAt(1000, 500);

        verify(hero).setLastAttackTime(1000);
    }

    @Test
    void shotPrintsTheElapsedTimeAndTheCooldown() {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setOut(new PrintStream(output));
        try {
            attackAt(1000, 500);
        } finally {
            System.setOut(original);
        }

        assertEquals("0.5" + System.lineSeparator() + "0.1" + System.lineSeparator(), output.toString());
    }
}
