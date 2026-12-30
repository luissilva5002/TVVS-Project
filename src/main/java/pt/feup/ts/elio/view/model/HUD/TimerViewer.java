package pt.feup.ts.elio.view.model.HUD;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.HUD.HPBar;
import pt.feup.ts.elio.model.HUD.HUDElement;
import pt.feup.ts.elio.model.HUD.Timer;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.model.Position;

public class TimerViewer extends HUDElementViewer{
    public TimerViewer (HUDElement timer){
        super(timer);
    }

    @Override
    public Timer getModel() {
        return (Timer) super.getModel();
    }

    @Override
    public void draw(GUI gui) {
        long rawTime = getModel().getTimeElapsed();

        long minutes = (rawTime / 1000) / 60;
        long seconds = (rawTime / 1000) % 60;

        String timeStr = String.format("%02d:%02d", minutes, seconds);

        gui.drawText(new Position(getModel().getArenaWidth() / 2 - 2, 1), timeStr, GUI.WHITE, null, true);
    }
}
