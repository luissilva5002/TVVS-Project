package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.IntroMenuViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class IntroMenuViewerWhiteBoxTests {

    @Test
    void drawsTheScreen() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new IntroMenuViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(40, 12), "Welcome to ELIO!", "#FFFFFF", true);
        verify(gui).drawText(new Position(38, 13), "Press SPACE to start", "#FFFFFF", false);
        verifyNoMoreInteractions(gui);
    }
}
