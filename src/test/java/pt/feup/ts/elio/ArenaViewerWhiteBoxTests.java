package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Runner;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.ArenaViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class ArenaViewerWhiteBoxTests {

    @Test
    void drawsEveryElement() throws IOException {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GUI gui = mock(GUI.class);
        arena.addEnemy(new Runner(20, 20, 0));
        arena.spawnProjectile(new Position(5, 5), Hero.Direction.UP, 1, 10, "#111111", 5, "*");
        arena.spawnSword(new Position(6, 6), "_", "#222222", 0.15);
        new ArenaViewer(arena).draw(gui);
        verify(gui).fillBackground(arena.getBackgroundColor(), 100, 25);
        verify(gui).drawText(new Position(40, 10), "X", "#FFD700", true);
        verify(gui).drawText(new Position(20, 20), "R", "#FF0000", true);
        verify(gui).drawText(new Position(5, 5), "*", "#111111", true);
        verify(gui).drawText(new Position(6, 6), "_", "#222222", true);
        verifyNoMoreInteractions(gui);
    }
}
