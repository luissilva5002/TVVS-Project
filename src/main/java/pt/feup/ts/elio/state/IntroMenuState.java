package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.controller.IntroMenuController;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.IntroMenuViewer;
import pt.feup.ts.elio.view.Viewer;

public class IntroMenuState extends MenuState {
    public IntroMenuState(Menu model){
        super(model);
        init();
    }

    @Override
    protected Controller<Menu> createController() {
        return new IntroMenuController(getModel());
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new IntroMenuViewer(getModel());
    }
}
