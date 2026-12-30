package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.controller.GameWinController;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.GameWinViewer;
import pt.feup.ts.elio.view.Viewer;

public class GameWinState extends State<Menu> {
    public GameWinState(Menu model) {
        super(model);
        init();
    }

    @Override
    protected Controller<Menu> createController() {
        return new GameWinController(getModel());
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new GameWinViewer(getModel());
    }
}
