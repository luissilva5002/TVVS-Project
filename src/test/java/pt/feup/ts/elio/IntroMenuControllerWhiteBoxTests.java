package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.controller.IntroMenuController;
import pt.feup.ts.elio.state.CharacterSelectionState;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class IntroMenuControllerWhiteBoxTests {

    @Test
    void quitKeyClosesTheWindow() throws IOException {
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        when(game.getGui()).thenReturn(gui);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new IntroMenuController(menu).processKey(game, new KeyStroke('q', false, false));
        verify(gui).close();
    }

    @Test
    void closingTheTerminalStopsTheGame() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new IntroMenuController(menu).processKey(game, new KeyStroke(KeyType.EOF));
        verify(game).setRunning(false);
    }

    @Test
    void otherKeysDoNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new IntroMenuController(menu).processKey(game, new KeyStroke('x', false, false));
        verifyNoInteractions(game);
    }

    @Test
    void stepDoesNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new IntroMenuController(menu).step(game, 100);
        verifyNoInteractions(game);
    }

    @Test
    void menuKeyOpensTheNextScreen() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new IntroMenuController(menu).processKey(game, new KeyStroke(' ', false, false));
        verify(game).setState(any(CharacterSelectionState.class));
    }
}
