package pt.feup.ts.elio.view.model.HUD;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.HUD.HUD;
import pt.feup.ts.elio.model.HUD.HUDElement;
import pt.feup.ts.elio.view.Viewer;


import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class HUDViewer extends Viewer<HUD> {
    private final List<HUDElementViewer> elementViewers;

    public HUDViewer(HUD hud) {
        super(hud);
        elementViewers = new ArrayList<>();
        for (HUDElement e : hud.getElements()) {
            elementViewers.add(e.createViewer());
        }
    }

    @Override
    public void draw(GUI gui) throws IOException {
        for (HUDElementViewer v : elementViewers) v.draw(gui);
    }
}
