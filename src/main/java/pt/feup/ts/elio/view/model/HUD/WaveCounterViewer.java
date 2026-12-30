package pt.feup.ts.elio.view.model.HUD;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.HUD.HUDElement;
import pt.feup.ts.elio.model.HUD.Timer;
import pt.feup.ts.elio.model.HUD.WaveCounter;
import pt.feup.ts.elio.model.Position;

public class WaveCounterViewer extends  HUDElementViewer {
    public WaveCounterViewer (HUDElement waveCounter){
        super(waveCounter);
    }

    @Override
    public WaveCounter getModel() {
        return (WaveCounter) super.getModel();
    }

    @Override
    public void draw(GUI gui) {
        int wave = getModel().getWave();

        String str = String.format("Current Wave: %02d", wave);

        gui.drawText(new Position(getModel().getArenaWidth() / 2 - 8, 0), str, "#949494", true);
    }
}
