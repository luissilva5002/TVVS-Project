package pt.feup.ts.elio;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.gui.LanternaGUI;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.state.GameState;
import pt.feup.ts.elio.state.State;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.longThat;
import static org.mockito.Mockito.CALLS_REAL_METHODS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doAnswer;

class GameMutationTests {
    private Game game;

    @BeforeEach
    void setUp() throws ReflectiveOperationException {
        game = mock(Game.class, CALLS_REAL_METHODS);
        Field field = Game.class.getDeclaredField("gui");
        field.setAccessible(true);
        field.set(game, mock(LanternaGUI.class));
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
        game.setState(state);
    }

    @Test
    void gameIsUpdatedWithTheTimePassedBetweenFrames() throws Exception {
        Arena arena = mock(Arena.class, org.mockito.Answers.RETURNS_DEEP_STUBS);
        GameState state = mock(GameState.class);
        when(state.getModel()).thenReturn(arena);
        stopOnStep(state);

        runLoop();

        verify(state).update(longThat(passed -> passed >= 0 && passed < 10_000));
    }

    @Test
    void fastFrameIsPaddedToTheFrameTime() throws Exception {
        stopOnStep(mock(State.class));
        long before = System.nanoTime();

        runLoop();

        assertTrue(System.nanoTime() - before >= 20_000_000L);
    }

    @Test
    void interruptionIsReported() throws Exception {
        game.setState(mock(State.class));
        PrintStream original = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setErr(new PrintStream(output));
        try {
            Thread.currentThread().interrupt();
            runLoop();
        } finally {
            System.setErr(original);
        }

        assertTrue(output.toString().contains("InterruptedException"));
    }
}
