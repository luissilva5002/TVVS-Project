package pt.feup.ts.elio.view.model;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.attackStrategies.SwordAttack;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.view.Viewer;

import java.io.IOException;

public class ArenaViewer extends Viewer<Arena> {
    public ArenaViewer(Arena model) {
        super(model);
    }

    @Override
    public void draw(GUI gui) throws IOException {
        gui.fillBackground(getModel().getBackgroundColor(), getModel().getWidth(), getModel().getHeight());

        ElementViewer heroViewer = new HeroViewer(getModel().getHero());
        heroViewer.draw(gui);

        for (Enemy enemy : getModel().getEnemies()){
            ElementViewer enemyViewer = new EnemyViewer(enemy);
            enemyViewer.draw(gui);
        }

        for(Projectile projectile : getModel().getActiveProjectiles()) {
            ElementViewer projectileViewer = new ProjectileViewer(projectile);
            projectileViewer.draw(gui);
        }

        for (SwordAttack effect : getModel().getEffects()) {
            new SwordViewer(effect).draw(gui);
        }
    }

}
