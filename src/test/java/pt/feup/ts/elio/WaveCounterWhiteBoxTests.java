package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.WaveCounter;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.WaveCounterViewer;

import static org.junit.jupiter.api.Assertions.*;

class WaveCounterWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        WaveCounter bar = new WaveCounter(arena);
        arena.getWaveManager().setCurrentWave(4);
        bar.update(arena);
        assertEquals(4, bar.getWave(), "getWave");
        assertEquals(100, bar.getArenaWidth(), "getArenaWidth");
    }

    @Test
    void createsItsViewer() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        WaveCounter bar = new WaveCounter(arena);
        assertInstanceOf(WaveCounterViewer.class, bar.createViewer(), "viewer");
    }
}
