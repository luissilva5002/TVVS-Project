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
import pt.feup.ts.elio.controller.PauseMenuController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.state.State;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PauseMenuControllerWhiteBoxTests {

    @Test
    void quitKeyClosesTheWindow() throws IOException {
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        when(game.getGui()).thenReturn(gui);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new PauseMenuController(menu, arena).processKey(game, new KeyStroke('q', false, false));
        verify(gui).close();
    }

    @Test
    void closingTheTerminalStopsTheGame() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new PauseMenuController(menu, arena).processKey(game, new KeyStroke(KeyType.EOF));
        verify(game).setRunning(false);
    }

    @Test
    void otherKeysDoNothing() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new PauseMenuController(menu, arena).processKey(game, new KeyStroke('x', false, false));
        verifyNoInteractions(game);
    }

    @Test
    void spaceResumesTheSameArena() throws IOException {
        Game game = mock(Game.class);
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new PauseMenuController(menu, arena).processKey(game, new KeyStroke(' ', false, false));
        ArgumentCaptor<State> next = ArgumentCaptor.forClass(State.class);
        verify(game).setState(next.capture());
        assertSame(arena, next.getValue().getModel(), "arena");
    }

    @ParameterizedTest
    @CsvSource({
            "500, false",
            "501, true"
    })
    void textBlinksAfterHalfASecond(long time, boolean blinking) throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new PauseMenuController(menu, arena).step(mock(Game.class), time);
        assertEquals(blinking, menu.isBlinking(), "blinking");
    }

    @ParameterizedTest
    @CsvSource({
            "1001, true",
            "1002, false"
    })
    void blinkTimerRestarts(long time, boolean blinking) throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        PauseMenuController controller = new PauseMenuController(menu, arena);
        controller.step(mock(Game.class), 501);
        controller.step(mock(Game.class), time);
        assertEquals(blinking, menu.isBlinking(), "blinking");
    }
}
