package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.controller.GameOverMenuController;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.GameOverMenuViewer;
import pt.feup.ts.elio.view.Viewer;

public class GameOverState extends MenuState{
    public GameOverState(Menu model) {
        super(model);
        init();
    }

    @Override
    protected Controller<Menu> createController() {
        return new GameOverMenuController(getModel());
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new GameOverMenuViewer(getModel());
    }
}
