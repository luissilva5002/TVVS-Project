package pt.feup.ts.elio.model.HUD;

import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.view.model.HUD.AmmoViewer;
import pt.feup.ts.elio.view.model.HUD.HUDElementViewer;

public class AmmoBar implements HUDElement {
    private int ammo;
    private int maxAmmo;
    private final int height;
    private boolean reloading;

    public AmmoBar(Arena arena){
        this.maxAmmo = ((Gunman)arena.getHero()).getMaxAmmo();
        this.ammo = ((Gunman)arena.getHero()).getAmmo();
        this.height = arena.getHeight();
        this.reloading = ((Gunman) arena.getHero()).isReloading();
    }

    public int getAmmo() {
        return ammo;
    }

    public int getMaxAmmo() {
        return maxAmmo;
    }

    public int getHeight() {
        return height;
    }

    public boolean isReloading() { return reloading; }

    @Override
    public void update(Arena arena) {
        this.maxAmmo = ((Gunman)arena.getHero()).getMaxAmmo();
        this.ammo = ((Gunman)arena.getHero()).getAmmo();
        this.reloading = ((Gunman) arena.getHero()).isReloading();
    }

    @Override
    public HUDElementViewer createViewer() {
        return new AmmoViewer(this);
    }
}
