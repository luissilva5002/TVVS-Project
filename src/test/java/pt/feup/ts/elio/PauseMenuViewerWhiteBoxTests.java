package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.PauseMenuViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class PauseMenuViewerWhiteBoxTests {

    @Test
    void showsBigTextWhileBlinking() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        menu.setBlinking(true);
        new PauseMenuViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(35, 8), " ___   _  _   _  ___  ___  ___ ", "#FFFFFF", true);
        verify(gui).drawText(new Position(35, 9), "| _ \\ /_\\| | | |/ __|| __||   \\", "#FFFFFF", true);
        verify(gui).drawText(new Position(35, 10), "|  _// _ \\ |_| |\\__ \\| _| | |) |", "#FFFFFF", true);
        verify(gui).drawText(new Position(35, 11), "|_| /_/ \\_\\___/ |___/|___||___/", "#FFFFFF", true);
        verify(gui).drawText(new Position(39, 13), "Press SPACE to unpause", "#FFFFFF", null, false);
        verifyNoMoreInteractions(gui);
    }

    @Test
    void showsOnlyTheHintOtherwise() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new PauseMenuViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(39, 13), "Press SPACE to unpause", "#FFFFFF", null, false);
        verifyNoMoreInteractions(gui);
    }
}
