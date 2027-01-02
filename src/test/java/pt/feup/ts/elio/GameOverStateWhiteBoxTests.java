package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.GameOverState;
import pt.feup.ts.elio.controller.GameOverMenuController;
import pt.feup.ts.elio.view.GameOverMenuViewer;

import static org.junit.jupiter.api.Assertions.*;

class GameOverStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        GameOverState state = new GameOverState(menu);
        assertInstanceOf(GameOverMenuController.class, state.getController(), "controller");
        assertInstanceOf(GameOverMenuViewer.class, state.getViewer(), "viewer");
        assertSame(menu, state.getModel(), "model");
    }
}
