package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.ManaBar;
import pt.feup.ts.elio.model.hero.Mage;
import pt.feup.ts.elio.view.model.HUD.ManaViewer;

import static org.junit.jupiter.api.Assertions.*;

class ManaBarWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Mage hero = new Mage(10, 10);
        Arena arena = new Arena(100, 30, hero);
        ManaBar bar = new ManaBar(arena);
        hero.setMana(2);
        bar.update(arena);
        assertEquals(2, bar.getMana(), "getMana");
        assertEquals(5, bar.getMaxMana(), "getMaxMana");
        assertEquals(30, bar.getHeight(), "getHeight");
    }

    @Test
    void createsItsViewer() {
        Mage hero = new Mage(10, 10);
        Arena arena = new Arena(100, 30, hero);
        ManaBar bar = new ManaBar(arena);
        assertInstanceOf(ManaViewer.class, bar.createViewer(), "viewer");
    }
}
