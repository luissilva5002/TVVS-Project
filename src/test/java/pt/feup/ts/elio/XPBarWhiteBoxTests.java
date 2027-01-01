package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.XPBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.XPBarViewer;

import static org.junit.jupiter.api.Assertions.*;

class XPBarWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        XPBar bar = new XPBar(arena);
        hero.setXp(40);
        hero.setLevel(3);
        bar.update(arena);
        assertEquals(40, bar.getXP(), "getXP");
        assertEquals(3, bar.getLevel(), "getLevel");
        assertEquals(100, bar.getXPToNextLevel(), "getXPToNextLevel");
        assertEquals(50, bar.getLevelCap(), "getLevelCap");
        assertEquals(100, bar.getArenaWidth(), "getArenaWidth");
    }

    @Test
    void createsItsViewer() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        XPBar bar = new XPBar(arena);
        assertInstanceOf(XPBarViewer.class, bar.createViewer(), "viewer");
    }
}
