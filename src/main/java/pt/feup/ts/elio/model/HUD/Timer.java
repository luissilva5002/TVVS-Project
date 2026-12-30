package pt.feup.ts.elio.model.HUD;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.view.model.HUD.HPBarViewer;
import pt.feup.ts.elio.view.model.HUD.HUDElementViewer;
import pt.feup.ts.elio.view.model.HUD.TimerViewer;

public class Timer implements HUDElement {
    private long timeElapsed;
    private final int arenaWidth;

    public Timer(Arena arena){
        this.timeElapsed = arena.getTimePlayed();
        this.arenaWidth = arena.getWidth();
    }

    public long getTimeElapsed() { return timeElapsed; }

    public int getArenaWidth() {
        return arenaWidth;
    }

    @Override
    public void update(Arena arena) {
        this.timeElapsed = arena.getTimePlayed();
    }

    @Override
    public HUDElementViewer createViewer() {
        return new TimerViewer(this);
    }
}
