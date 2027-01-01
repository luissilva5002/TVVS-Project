package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.ShieldBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.ShieldBarViewer;

import static org.junit.jupiter.api.Assertions.*;

class ShieldBarWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        ShieldBar bar = new ShieldBar(arena);
        hero.setMaxShield(50);
        hero.setShield(20);
        bar.update(arena);
        assertEquals(20, bar.getShield(), "getShield");
        assertEquals(50, bar.getMaxShield(), "getMaxShield");
    }

    @Test
    void createsItsViewer() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        ShieldBar bar = new ShieldBar(arena);
        assertInstanceOf(ShieldBarViewer.class, bar.createViewer(), "viewer");
    }
}
