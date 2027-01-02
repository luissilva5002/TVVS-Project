package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.SwordAttack;
import pt.feup.ts.elio.view.model.SwordViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class SwordViewerWhiteBoxTests {

    @Test
    void drawsTheSlash() throws IOException {
        SwordAttack attack = new SwordAttack(new Position(3, 4), "|", "#222222", 0.15);
        GUI gui = mock(GUI.class);
        new SwordViewer(attack).draw(gui);
        verify(gui).drawText(new Position(3, 4), "|", "#222222", true);
    }
}
