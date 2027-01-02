package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.HPBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.HPBarViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class HPBarViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "120, 20, #00FF0A",
            "61, 11, #00FF0A",
            "60, 11, #FFFF00",
            "25, 5, #FFFF00",
            "24, 5, #FF000D"
    })
    void colorFollowsHealth(int hp, int filled, String color) throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setHP(hp);
        GUI gui = mock(GUI.class);
        new HPBarViewer(new HPBar(arena)).draw(gui);
        String bar = "|".repeat(filled) + " ".repeat(20 - filled);
        verify(gui).drawText(new Position(0, 0), "♥ [" + bar + "] " + hp + "/120", color, "#002011", false);
    }
}
