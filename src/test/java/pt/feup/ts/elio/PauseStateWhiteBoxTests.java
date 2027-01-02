package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.PauseState;
import pt.feup.ts.elio.controller.PauseMenuController;
import pt.feup.ts.elio.view.PauseMenuViewer;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Warrior;

import static org.junit.jupiter.api.Assertions.*;

class PauseStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        PauseState state = new PauseState(menu, arena);
        assertInstanceOf(PauseMenuController.class, state.getController(), "controller");
        assertInstanceOf(PauseMenuViewer.class, state.getViewer(), "viewer");
        assertSame(menu, state.getModel(), "model");
    }
}
