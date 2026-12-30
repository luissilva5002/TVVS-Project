package pt.feup.ts.elio.view;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Element;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.view.model.ArenaViewer;
import pt.feup.ts.elio.view.model.HUD.HUDViewer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GameViewer extends Viewer<Arena> {
    private final ArenaViewer arenaViewer;
    private final HUDViewer hudViewer;

    public GameViewer(Arena arena, HUD hud) {
        super(arena);
        this.arenaViewer = new ArenaViewer(arena);
        this.hudViewer = new HUDViewer(hud);
    }

    public void draw(GUI gui) throws IOException {
        arenaViewer.draw(gui);
        hudViewer.draw(gui);
        gui.refresh();
    }
}