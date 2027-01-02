package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.WaveCounter;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.WaveCounterViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class WaveCounterViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "4, Current Wave: 04",
            "12, Current Wave: 12"
    })
    void showsTheWave(int wave, String text) throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.getWaveManager().setCurrentWave(wave);
        GUI gui = mock(GUI.class);
        new WaveCounterViewer(new WaveCounter(arena)).draw(gui);
        verify(gui).drawText(new Position(42, 0), text, "#949494", true);
    }
}
