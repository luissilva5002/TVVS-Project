package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.HPBar;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.HPBarViewer;

import static org.junit.jupiter.api.Assertions.*;

class HPBarWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        HPBar bar = new HPBar(arena);
        hero.setHP(70);
        bar.update(arena);
        assertEquals(70, bar.getHP(), "getHP");
        assertEquals(120, bar.getMaxHP(), "getMaxHP");
    }

    @Test
    void createsItsViewer() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        HPBar bar = new HPBar(arena);
        assertInstanceOf(HPBarViewer.class, bar.createViewer(), "viewer");
    }
}
