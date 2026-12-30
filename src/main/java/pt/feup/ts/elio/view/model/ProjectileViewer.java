package pt.feup.ts.elio.view.model;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Element;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.enemy.Enemy;

import java.io.IOException;

public class ProjectileViewer extends ElementViewer{
    public ProjectileViewer(Element model) {
        super(model);
    }
    @Override
    public Projectile getModel() {
        return (Projectile) super.getModel();
    }
    @Override
    public void draw(GUI gui) throws IOException {
        String symbol = getModel().getSymbol();
        Position position = getModel().getPosition();
        gui.drawText(position, symbol, getModel().getColor(), true);
    }
}
