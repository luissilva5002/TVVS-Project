package pt.feup.ts.elio;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.gui.LanternaGUI;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.arena.WaveManager;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Hero.HeroType;
import pt.feup.ts.elio.state.GameOverState;
import pt.feup.ts.elio.state.GameState;
import pt.feup.ts.elio.state.GameWinState;
import pt.feup.ts.elio.state.LevelUpState;
import pt.feup.ts.elio.state.State;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class GameWhiteBoxTests {
    private Game game;
    private LanternaGUI gui;

    @BeforeEach
    void setUp() throws ReflectiveOperationException {
        // a Game whose constructor never runs, so no window is opened
        game = mock(Game.class, CALLS_REAL_METHODS);
        gui = mock(LanternaGUI.class);
        Field field = Game.class.getDeclaredField("gui");
        field.setAccessible(true);
        field.set(game, gui);
        game.setRunning(true);
    }

    private void runLoop() throws ReflectiveOperationException {
        Method start = Game.class.getDeclaredMethod("start");
        start.setAccessible(true);
        start.invoke(game);
    }

    private void stopOnStep(State<?> state) throws IOException {
        doAnswer(invocation -> {
            game.setRunning(false);
            return null;
        }).when(state).step(any(Game.class), any(GUI.class), anyLong());
    }

    private GameState playing(Arena arena) {
        GameState state = mock(GameState.class);
        when(state.getModel()).thenReturn(arena);
        game.setState(state);
        return state;
    }

    private Arena arena(boolean finished, boolean over, int levels) {
        Arena arena = mock(Arena.class);
        WaveManager waves = mock(WaveManager.class);
        Hero hero = mock(Hero.class, RETURNS_DEEP_STUBS);
        when(waves.isFinished()).thenReturn(finished);
        when(hero.getType()).thenReturn(HeroType.GUNMAN);
        when(arena.getWaveManager()).thenReturn(waves);
        when(arena.getHero()).thenReturn(hero);
        when(arena.isGameOver()).thenReturn(over);
        when(arena.isHeroLevelUp()).thenReturn(levels);
        return arena;
    }

    private void pressEndOfFile() throws IOException {
        when(gui.getKey()).thenReturn(new KeyStroke(KeyType.EOF));
    }

    @Test
    void settersAndGettersReflectTheGame() {
        State<?> state = mock(State.class);
        game.setState(state);

        assertSame(state, game.getState());
        assertSame(gui, game.getGui());
        assertTrue(game.isRunning());
        game.setRunning(false);
        assertFalse(game.isRunning());
    }

    @Test
    void loopStepsDrawsAndClosesTheGui() throws Exception {
        State<?> state = mock(State.class);
        game.setState(state);
        stopOnStep(state);

        runLoop();

        verify(state).draw(gui);
        verify(gui).close();
    }

    @Test
    void slowFrameDoesNotSleep() throws Exception {
        State<?> state = mock(State.class);
        game.setState(state);
        doAnswer(invocation -> {
            long end = System.currentTimeMillis() + 40;
            while (System.currentTimeMillis() < end) {
                Thread.onSpinWait();
            }
            game.setRunning(false);
            return null;
        }).when(state).step(any(Game.class), any(GUI.class), anyLong());

        runLoop();

        verify(gui).close();
    }

    @Test
    void interruptionEndsTheLoop() throws Exception {
        State<?> state = mock(State.class);
        game.setState(state);
        Thread.currentThread().interrupt();

        runLoop();

        verify(gui).close();
        assertFalse(Thread.interrupted());
    }

    @Test
    void ongoingGameIsUpdatedAndKeepsItsState() throws Exception {
        GameState state = playing(arena(false, false, 0));
        stopOnStep(state);

        runLoop();

        verify(state).update(anyLong());
        assertSame(state, game.getState());
    }

    @Test
    void finishedWavesLeadToTheWinScreen() throws Exception {
        playing(arena(true, false, 0));
        pressEndOfFile();

        runLoop();

        assertInstanceOf(GameWinState.class, game.getState());
    }

    @Test
    void deadHeroLeadsToTheGameOverScreen() throws Exception {
        playing(arena(false, true, 0));
        pressEndOfFile();

        runLoop();

        assertInstanceOf(GameOverState.class, game.getState());
    }

    @Test
    void levelUpLeadsToTheLevelUpScreen() throws Exception {
        playing(arena(false, false, 1));
        pressEndOfFile();

        runLoop();

        assertInstanceOf(LevelUpState.class, game.getState());
    }
}
