package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.HUD.AmmoBar;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.view.model.HUD.AmmoViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class AmmoViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "20, 20, false, 6, 6, ''",
            "20, 0, false, 6, 0, ' [R] Reload'",
            "20, 10, true, 6, 3, ' ⟳'",
            "89, 89, false, 29, 29, ''",
            "90, 90, false, 30, 30, ''",
            "120, 60, false, 30, 15, ''"
    })
    void barShowsAmmoAndStatus(int max, int ammo, boolean reloading, int width, int filled, String status) throws IOException {
        Gunman hero = new Gunman(10, 10);
        Arena arena = new Arena(100, 30, hero);
        hero.setMaxAmmo(max);
        hero.setAmmo(ammo);
        Runnable reload = reloading ? hero::reload : () -> { };
        reload.run();
        GUI gui = mock(GUI.class);
        new AmmoViewer(new AmmoBar(arena)).draw(gui);
        String bar = "|".repeat(filled) + " ".repeat(width - filled);
        verify(gui).drawText(new Position(0, 29), "* [" + bar + "] " + ammo + "/" + max + status, "#FF7518", "#002011", false);
    }
}
