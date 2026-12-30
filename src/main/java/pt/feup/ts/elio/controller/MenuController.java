package pt.feup.ts.elio.controller;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;


import java.io.IOException;

public abstract class MenuController extends Controller<Menu> {

    public MenuController(Menu model) {
        super(model);
    }

    public abstract void processKey(Game game, KeyStroke key) throws IOException;
    public abstract void step(Game game, long time) throws  IOException;
}
