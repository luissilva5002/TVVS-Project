package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.state.GameState;
import pt.feup.ts.elio.controller.GameController;
import pt.feup.ts.elio.view.GameViewer;

import static org.junit.jupiter.api.Assertions.*;

class GameStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameState state = new GameState(arena);
        assertInstanceOf(GameController.class, state.getController(), "controller");
        assertInstanceOf(GameViewer.class, state.getViewer(), "viewer");
        assertSame(arena, state.getModel(), "model");
    }

    @Test
    void updateAdvancesTheArena() {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameState state = new GameState(arena);
        state.update(2000);
        assertEquals(1, arena.getWaveManager().getCurrentWave(), "wave");
    }
}
