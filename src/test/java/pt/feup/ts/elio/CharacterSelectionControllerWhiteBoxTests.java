package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.controller.CharacterSelectionController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.state.State;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CharacterSelectionControllerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "w, WARRIOR",
            "m, MAGE",
            "g, GUNMAN"
    })
    void letterStartsTheGameWithThatHero(char key, Hero.HeroType type) throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new CharacterSelectionController(menu).processKey(game, new KeyStroke(key, false, false));
        ArgumentCaptor<State> next = ArgumentCaptor.forClass(State.class);
        verify(game).setState(next.capture());
        Arena arena = (Arena) next.getValue().getModel();
        assertEquals(type, arena.getHero().getType(), "hero");
    }

    @Test
    void quitKeyClosesTheWindow() throws IOException {
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        when(game.getGui()).thenReturn(gui);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new CharacterSelectionController(menu).processKey(game, new KeyStroke('q', false, false));
        verify(gui).close();
    }

    @Test
    void closingTheTerminalStopsTheGame() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new CharacterSelectionController(menu).processKey(game, new KeyStroke(KeyType.EOF));
        verify(game).setRunning(false);
    }

    @Test
    void otherKeysDoNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new CharacterSelectionController(menu).processKey(game, new KeyStroke('x', false, false));
        verifyNoInteractions(game);
    }

    @Test
    void stepDoesNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        new CharacterSelectionController(menu).step(game, 100);
        verifyNoInteractions(game);
    }
}
