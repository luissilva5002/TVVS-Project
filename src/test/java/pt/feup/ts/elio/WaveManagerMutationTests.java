package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.arena.WaveManager;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.mockito.Mockito.mock;

class WaveManagerMutationTests {
    @Test
    void theLastWaveIsNotYetFinished() {
        WaveManager manager = new WaveManager(mock(Arena.class));
        manager.setCurrentWave(30);

        assertFalse(manager.isFinished());
    }
}
