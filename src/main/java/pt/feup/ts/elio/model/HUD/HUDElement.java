package pt.feup.ts.elio.model.HUD;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.view.model.HUD.HUDElementViewer;

public interface HUDElement {

    void update(Arena arena);
    HUDElementViewer createViewer();

}
