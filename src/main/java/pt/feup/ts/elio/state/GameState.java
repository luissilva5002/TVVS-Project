package pt.feup.ts.elio.state;

import pt.feup.ts.elio.controller.GameController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.view.GameViewer;
import pt.feup.ts.elio.view.Viewer;
import pt.feup.ts.elio.controller.Controller;

public class GameState extends State<Arena> {
    private final HUD hud;

    public GameState(Arena arena){
        super(arena);
        this.hud = new HUD(getModel());
        init();
    }

    @Override
    protected Controller<Arena> createController() {
        return new GameController(getModel());
    }

    @Override
    protected Viewer<Arena> createViewer() {
        return new GameViewer(getModel(), hud);
    }

    public void update(long deltaMillis){
        hud.update(getModel());
        getModel().update(deltaMillis);
    }
}
