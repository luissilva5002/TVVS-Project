package pt.feup.ts.elio.model.HUD;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.view.model.HUD.HPBarViewer;
import pt.feup.ts.elio.view.model.HUD.HUDElementViewer;
import pt.feup.ts.elio.view.model.HUD.ShieldBarViewer;

public class ShieldBar implements HUDElement {
    private int maxShield;
    private int shield;

    public ShieldBar(Arena arena){
        this.maxShield = arena.getHero().getMaxShield();
        this.shield = arena.getHero().getShield();
    }

    public int getShield() {
        return shield;
    }

    public int getMaxShield() {
        return maxShield;
    }

    @Override
    public void update(Arena arena) {
        this.maxShield = arena.getHero().getMaxShield();
        this.shield = arena.getHero().getShield();
    }

    @Override
    public HUDElementViewer createViewer() {
        return new ShieldBarViewer(this);
    }
}
