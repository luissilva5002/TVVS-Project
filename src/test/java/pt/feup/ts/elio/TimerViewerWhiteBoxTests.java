package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.Timer;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.TimerViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class TimerViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "0, 00:00",
            "65000, 01:05",
            "600999, 10:00"
    })
    void showsMinutesAndSeconds(long millis, String text) throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        arena.increaseTime(millis);
        GUI gui = mock(GUI.class);
        new TimerViewer(new Timer(arena)).draw(gui);
        verify(gui).drawText(new Position(48, 1), text, GUI.WHITE, null, true);
    }
}
