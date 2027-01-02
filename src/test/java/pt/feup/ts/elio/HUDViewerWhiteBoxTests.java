package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.HUDViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class HUDViewerWhiteBoxTests {

    @Test
    void drawsEveryBar() throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        GUI gui = mock(GUI.class);
        new HUDViewer(new HUD(arena)).draw(gui);
        verify(gui).drawText(new Position(48, 1), "00:00", GUI.WHITE, null, true);
        verify(gui).drawText(new Position(42, 0), "Current Wave: 00", "#949494", true);
    }
}
