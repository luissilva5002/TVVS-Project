package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.util.Map;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.controller.GameController;
import pt.feup.ts.elio.controller.HeroController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.hero.Gunman;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.state.PauseState;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;

class GameControllerWhiteBoxTests {

    private interface HeroMove {
        void apply(HeroController controller, Arena arena);
    }

    @ParameterizedTest
    @CsvSource({
            "ArrowUp, w",
            "ArrowDown, s",
            "ArrowLeft, a",
            "ArrowRight, d"
    })
    void arrowsAndLettersMoveTheHero(KeyType arrow, char letter) throws IOException {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameController controller = new GameController(arena);
        HeroController hero = mock(HeroController.class);
        controller.setHeroController(hero);
        controller.processKey(mock(Game.class), new KeyStroke(arrow));
        controller.processKey(mock(Game.class), new KeyStroke(letter, false, false));
        Map<KeyType, HeroMove> moves = Map.of(KeyType.ArrowUp, HeroController::moveUp, KeyType.ArrowDown, HeroController::moveDown,
                KeyType.ArrowLeft, HeroController::moveLeft, KeyType.ArrowRight, HeroController::moveRight);
        moves.get(arrow).apply(verify(hero, times(2)), arena);
        verifyNoMoreInteractions(hero);
    }

    @Test
    void spaceAttacks() throws IOException {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameController controller = new GameController(arena);
        HeroController hero = mock(HeroController.class);
        controller.setHeroController(hero);
        controller.processKey(mock(Game.class), new KeyStroke(' ', false, false));
        verify(hero).attack(arena);
    }

    @Test
    void escapePausesTheGame() throws IOException {
        Game game = mock(Game.class);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameController controller = new GameController(arena);
        controller.processKey(game, new KeyStroke(KeyType.Escape));
        verify(game).setState(any(PauseState.class));
    }

    @ParameterizedTest
    @CsvSource({
            "r, true",
            "x, false"
    })
    void gunmanReloadsWithR(char key, boolean reloading) throws IOException {
        Gunman gunman = new Gunman(40, 10);
        gunman.setAmmo(3);
        GameController controller = new GameController(new Arena(100, 25, gunman));
        controller.processKey(mock(Game.class), new KeyStroke(key, false, false));
        assertEquals(reloading, gunman.isReloading(), "reloading");
    }

    @Test
    void otherHeroesIgnoreReload() throws IOException {
        Game game = mock(Game.class);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameController controller = new GameController(arena);
        controller.processKey(game, new KeyStroke('r', false, false));
        verifyNoInteractions(game);
    }

    @Test
    void stepAddsElapsedTime() throws IOException {
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        GameController controller = new GameController(arena);
        controller.step(mock(Game.class), 1000);
        controller.step(mock(Game.class), 1025);
        assertEquals(25, arena.getTimePlayed(), "time");
    }

    @Test
    void quitKeyClosesTheWindow() throws IOException {
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        when(game.getGui()).thenReturn(gui);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new GameController(arena).processKey(game, new KeyStroke('q', false, false));
        verify(gui).close();
    }

    @Test
    void closingTheTerminalStopsTheGame() throws IOException {
        Game game = mock(Game.class);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new GameController(arena).processKey(game, new KeyStroke(KeyType.EOF));
        verify(game).setRunning(false);
    }

    @Test
    void unboundKeysDoNothing() throws IOException {
        Game game = mock(Game.class);
        Arena arena = new Arena(100, 25, new Warrior(40, 10));
        new GameController(arena).processKey(game, new KeyStroke('x', false, false));
        verifyNoInteractions(game);
    }
}
