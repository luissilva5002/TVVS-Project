package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.AmmoBar;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.view.model.HUD.AmmoViewer;

import static org.junit.jupiter.api.Assertions.*;

class AmmoBarWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Gunman hero = new Gunman(10, 10);
        Arena arena = new Arena(100, 30, hero);
        AmmoBar bar = new AmmoBar(arena);
        hero.setAmmo(7);
        hero.reload();
        bar.update(arena);
        assertEquals(7, bar.getAmmo(), "getAmmo");
        assertEquals(20, bar.getMaxAmmo(), "getMaxAmmo");
        assertEquals(30, bar.getHeight(), "getHeight");
        assertEquals(true, bar.isReloading(), "isReloading");
    }

    @Test
    void createsItsViewer() {
        Gunman hero = new Gunman(10, 10);
        Arena arena = new Arena(100, 30, hero);
        AmmoBar bar = new AmmoBar(arena);
        assertInstanceOf(AmmoViewer.class, bar.createViewer(), "viewer");
    }
}
