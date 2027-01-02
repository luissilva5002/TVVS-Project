package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.controller.GameController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Gunman;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class GameControllerMutationTests {
    @Test
    void exposesItsHeroController() {
        Arena arena = new Arena(100, 25, new Gunman(10, 10));

        assertNotNull(new GameController(arena).getHeroController());
    }
}
