package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.CharacterSelectionState;
import pt.feup.ts.elio.controller.CharacterSelectionController;
import pt.feup.ts.elio.view.CharacterSelectionViewer;

import static org.junit.jupiter.api.Assertions.*;

class CharacterSelectionStateWhiteBoxTests {

    @Test
    void wiresItsControllerAndViewer() {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        CharacterSelectionState state = new CharacterSelectionState(menu);
        assertInstanceOf(CharacterSelectionController.class, state.getController(), "controller");
        assertInstanceOf(CharacterSelectionViewer.class, state.getViewer(), "viewer");
        assertSame(menu, state.getModel(), "model");
    }
}
