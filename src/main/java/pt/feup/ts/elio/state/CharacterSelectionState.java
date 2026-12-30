package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.CharacterSelectionController;
import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.CharacterSelectionViewer;
import pt.feup.ts.elio.view.Viewer;

public class CharacterSelectionState extends MenuState {
    public CharacterSelectionState(Menu menu){
        super(menu);
        init();
    }

    @Override
    protected Controller<Menu> createController() {
        return new CharacterSelectionController(getModel());
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new CharacterSelectionViewer(getModel());
    }
}
