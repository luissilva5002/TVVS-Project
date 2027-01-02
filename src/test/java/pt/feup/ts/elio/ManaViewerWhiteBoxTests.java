package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.ManaBar;
import pt.feup.ts.elio.model.hero.Mage;
import pt.feup.ts.elio.view.model.HUD.ManaViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class ManaViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "5, 2, 5, 2",
            "25, 25, 20, 20",
            "20, 10, 20, 10"
    })
    void barIsCappedAtTwenty(int max, int mana, int width, int filled) throws IOException {
        Mage hero = new Mage(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setMaxMana(max);
        hero.setMana(mana);
        GUI gui = mock(GUI.class);
        new ManaViewer(new ManaBar(arena)).draw(gui);
        String bar = "|".repeat(filled) + " ".repeat(width - filled);
        verify(gui).drawText(new Position(0, 29), "♦ [" + bar + "] " + mana + "/" + max, "#8A2BE2", "#002011", false);
    }
}
