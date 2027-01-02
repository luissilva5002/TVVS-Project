package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.GameWinViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class GameWinViewerWhiteBoxTests {

    @Test
    void drawsTheScreen() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new GameWinViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(42, 12), "You ", "#FFFFFF", false);
        verify(gui).drawText(new Position(46, 12), "WON!! ", "#EFBF04", true);
        verify(gui).drawText(new Position(52, 12), "Yipee!", "#FFFFFF", false);
        verifyNoMoreInteractions(gui);
    }
}
