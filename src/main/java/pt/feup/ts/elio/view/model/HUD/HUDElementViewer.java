package pt.feup.ts.elio.view.model.HUD;

import pt.feup.ts.elio.model.HUD.HUDElement;
import pt.feup.ts.elio.view.Viewer;

public abstract class HUDElementViewer extends Viewer<HUDElement> {
    public HUDElementViewer(HUDElement model) {
        super(model);
    }
}
