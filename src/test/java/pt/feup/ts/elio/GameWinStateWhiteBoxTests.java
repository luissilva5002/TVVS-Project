package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.GameWinState;
import pt.feup.ts.elio.controller.GameWinController;
import pt.feup.ts.elio.view.GameWinViewer;

import static org.junit.jupiter.api.Assertions.*;

class GameWinStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GameWinState state = new GameWinState(menu);
        assertInstanceOf(GameWinController.class, state.getController(), "controller");
        assertInstanceOf(GameWinViewer.class, state.getViewer(), "viewer");
        assertSame(menu, state.getModel(), "model");
    }
}
