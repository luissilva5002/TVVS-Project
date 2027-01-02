package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.IntroMenuState;
import pt.feup.ts.elio.controller.IntroMenuController;
import pt.feup.ts.elio.view.IntroMenuViewer;

import static org.junit.jupiter.api.Assertions.*;

class IntroMenuStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        IntroMenuState state = new IntroMenuState(menu);
        assertInstanceOf(IntroMenuController.class, state.getController(), "controller");
        assertInstanceOf(IntroMenuViewer.class, state.getViewer(), "viewer");
        assertSame(menu, state.getModel(), "model");
    }
}
