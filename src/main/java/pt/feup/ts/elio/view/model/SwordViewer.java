package pt.feup.ts.elio.view.model;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Element;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.attackStrategies.SwordAttack;

import java.io.IOException;

public class SwordViewer extends ElementViewer{
    public SwordViewer(Element model) {
        super(model);
    }

    public SwordAttack getModel() {
        return (SwordAttack) super.getModel();
    }

    @Override
    public void draw(GUI gui) throws IOException {
        String symbol = getModel().getSymbol();
        String color = getModel().getColor();
        Position position = getModel().getPosition();

        gui.drawText(position, symbol, color, true);
    }


}
