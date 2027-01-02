package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.GameViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class GameViewerWhiteBoxTests {

    @Test
    void drawsArenaAndHudThenRefreshes() throws IOException {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GUI gui = mock(GUI.class);
        new GameViewer(arena, new HUD(arena)).draw(gui);
        verify(gui).fillBackground(arena.getBackgroundColor(), 100, 25);
        verify(gui).drawText(new Position(48, 1), "00:00", GUI.WHITE, null, true);
        verify(gui).refresh();
    }
}
