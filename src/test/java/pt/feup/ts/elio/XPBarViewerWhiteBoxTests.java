package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.XPBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.XPBarViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class XPBarViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "1, 50, 71, 'LVL: 1 ', 10",
            "9, 0, 71, 'LVL: 9 ', 0",
            "10, 25, 70, 'LVL: 10 ', 5",
            "50, 100, 69, 'LVL: MAX ', 20"
    })
    void showsLevelAndProgress(int level, int xp, int x, String label, int filled) throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setLevel(level);
        hero.setXp(xp);
        GUI gui = mock(GUI.class);
        new XPBarViewer(new XPBar(arena)).draw(gui);
        String bar = "[" + "=".repeat(filled) + " ".repeat(20 - filled) + "] ";
        verify(gui).drawText(new Position(x, 0), label.stripTrailing() + " " + bar, "#00FFFF", true);
    }
}
