package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.controller.PauseMenuController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.view.PauseMenuViewer;
import pt.feup.ts.elio.view.Viewer;

public class PauseState extends State<Menu> {
    private final Arena previousState;

    public PauseState(Menu model, Arena previousState){
        super(model);
        this.previousState = previousState;
        init();
    }

    @Override
    protected Controller<Menu> createController() {
        return new PauseMenuController(getModel(), previousState);
    }

    @Override
    protected Viewer<Menu> createViewer() {
        return new PauseMenuViewer(getModel());
    }

}
