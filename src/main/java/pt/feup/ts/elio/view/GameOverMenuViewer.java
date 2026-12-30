package pt.feup.ts.elio.view;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.gui.LanternaGUI;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.model.Position;
import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;

public class GameOverMenuViewer extends MenuViewer {

    public GameOverMenuViewer(Menu menu){
        super(menu);
    }

    @Override
    public void draw(GUI gui) {
        gui.fillBackground(getModel().getBackgroundColor(), getModel().getWidth(), getModel().getHeight());

        gui.drawText(new Position(45,12), "You DIED!", getModel().getTextColor(),true);
        gui.drawText(new Position(40, 13), "Press \"R\" to RESTART", GUI.WHITE, false);
    }
}
