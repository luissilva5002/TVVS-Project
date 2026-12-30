package pt.feup.ts.elio.controller;

import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.state.CharacterSelectionState;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

import java.io.IOException;

public class IntroMenuController extends MenuController {

    public IntroMenuController(Menu model) {
        super(model);
    }

    @Override
    public void processKey(Game game, KeyStroke key) throws IOException {

        if((key.getKeyType() == KeyType.Character && key.getCharacter() == ' ')) {
            game.setState(new CharacterSelectionState(new Menu("#002B17", GUI.WHITE, 100, 25)));
        }

        if((key.getKeyType() == KeyType.Character && key.getCharacter() == 'q')) {
            game.getGui().close();
        }

        if (key.getKeyType() == KeyType.EOF) {
            game.setRunning(false);
        }

    }

    @Override
    public void step(Game game, long time) throws IOException {
        //nothing here for now, could make the selected buttons blink
    }

}
