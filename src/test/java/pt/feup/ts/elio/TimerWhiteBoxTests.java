package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.Timer;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HUD.TimerViewer;

import static org.junit.jupiter.api.Assertions.*;

class TimerWhiteBoxTests {

    @Test
    void updateCopiesTheCurrentValues() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        Timer bar = new Timer(arena);
        arena.increaseTime(1500);
        bar.update(arena);
        assertEquals(1500L, bar.getTimeElapsed(), "getTimeElapsed");
        assertEquals(100, bar.getArenaWidth(), "getArenaWidth");
    }

    @Test
    void createsItsViewer() {
        Warrior hero = new Warrior(10, 10);
        Arena arena = new Arena(100, 30, hero);
        Timer bar = new Timer(arena);
        assertInstanceOf(TimerViewer.class, bar.createViewer(), "viewer");
    }
}
