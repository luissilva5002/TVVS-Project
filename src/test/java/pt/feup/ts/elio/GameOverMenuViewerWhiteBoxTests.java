package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.GameOverMenuViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class GameOverMenuViewerWhiteBoxTests {

    @Test
    void drawsTheScreen() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new GameOverMenuViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(45, 12), "You DIED!", "#FFFFFF", true);
        verify(gui).drawText(new Position(40, 13), "Press \"R\" to RESTART", GUI.WHITE, false);
        verifyNoMoreInteractions(gui);
    }
}
