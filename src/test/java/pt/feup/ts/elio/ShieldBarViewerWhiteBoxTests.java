package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.ShieldBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.ShieldBarViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class ShieldBarViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "50, 20, 10, 4",
            "99, 99, 19, 19",
            "100, 50, 20, 10",
            "200, 200, 20, 20"
    })
    void barShowsShield(int max, int shield, int width, int filled) throws IOException {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setMaxShield(max);
        hero.setShield(shield);
        GUI gui = mock(GUI.class);
        new ShieldBarViewer(new ShieldBar(arena)).draw(gui);
        String bar = "|".repeat(filled) + " ".repeat(width - filled);
        verify(gui).drawText(new Position(0, 1), "⛨ [" + bar + "] " + shield + "/" + max, "#3CDFFF", "#002011", false);
    }

    @org.junit.jupiter.api.Test
    void noShieldDrawsNothing() {
        GUI gui = mock(GUI.class);

        new ShieldBarViewer(new ShieldBar(new Arena(100, 30, new Warrior(10, 10)))).draw(gui);

        verifyNoInteractions(gui);
    }
}
