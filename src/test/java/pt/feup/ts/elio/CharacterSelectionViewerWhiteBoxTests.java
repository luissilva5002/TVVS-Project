package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.CharacterSelectionViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class CharacterSelectionViewerWhiteBoxTests {

    @Test
    void drawsTheScreen() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GUI gui = mock(GUI.class);
        new CharacterSelectionViewer(menu).draw(gui);
        verify(gui).fillBackground("#000000", 100, 25);
        verify(gui).drawText(new Position(36, 3), "==============================", "#FFFFFF", true);
        verify(gui).drawText(new Position(38, 4), "IDENTIFY YOURSELF, SURVIVOR", "#FFFFFF", true);
        verify(gui).drawText(new Position(36, 5), "==============================", "#FFFFFF", true);
        verify(gui).drawText(new Position(36, 9), "[W]", "#FFD700", true);
        verify(gui).drawText(new Position(40, 9), "-> WARRIOR", "#FFFFFF", true);
        verify(gui).drawText(new Position(43, 10), "High HP, Close Quarters", "#AAAAAA", false);
        verify(gui).drawText(new Position(36, 12), "[M]", "#FFD700", true);
        verify(gui).drawText(new Position(40, 12), "-> MAGE", "#FFFFFF", true);
        verify(gui).drawText(new Position(43, 13), "Medium Range, Mana", "#AAAAAA", false);
        verify(gui).drawText(new Position(36, 15), "[G]", "#FFD700", true);
        verify(gui).drawText(new Position(40, 15), "-> GUNMAN", "#FFFFFF", true);
        verify(gui).drawText(new Position(43, 16), "Long Range, Fast Fire", "#AAAAAA", false);
        verify(gui).drawText(new Position(33, 20), "Press the corresponding key to start", "#FFFFFF", false);
        verifyNoMoreInteractions(gui);
    }
}
