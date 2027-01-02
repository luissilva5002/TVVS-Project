package pt.feup.ts.elio;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import pt.feup.ts.elio.gui.LanternaGUI;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.state.IntroMenuState;

import java.awt.event.WindowListener;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LanternaGUIConstructorWhiteBoxTests {

    private static MockedConstruction<DefaultTerminalFactory> factoryReturning(Terminal terminal) {
        return mockConstruction(DefaultTerminalFactory.class, (factory, context) -> {
            when(factory.setInitialTerminalSize(any())).thenReturn(factory);
            when(factory.setPreferTerminalEmulator(true)).thenReturn(factory);
            when(factory.createTerminal()).thenReturn(terminal);
        });
    }

    @Test
    void constructorStartsAScreenOnTheTerminal() throws IOException {
        TextGraphics graphics = mock(TextGraphics.class);
        try (MockedConstruction<DefaultTerminalFactory> factories = factoryReturning(mock(Terminal.class));
             MockedConstruction<TerminalScreen> screens = mockConstruction(TerminalScreen.class,
                     (screen, context) -> when(screen.newTextGraphics()).thenReturn(graphics))) {

            LanternaGUI gui = new LanternaGUI(100, 25);

            TerminalScreen screen = screens.constructed().get(0);
            verify(screen).setCursorPosition(null);
            verify(screen).startScreen();
            verify(screen).doResizeIfNecessary();
            assertSame(screen, gui.getScreen());
            assertSame(graphics, gui.getGraphics());
        }
    }

    @Test
    void windowTerminalGetsACloseListener() throws IOException {
        SwingTerminalFrame window = mock(SwingTerminalFrame.class);
        try (MockedConstruction<DefaultTerminalFactory> factories = factoryReturning(window);
             MockedConstruction<TerminalScreen> screens = mockConstruction(TerminalScreen.class)) {

            new LanternaGUI(100, 25);

            verify(window).addWindowListener(any(WindowListener.class));
        }
    }

    @Test
    void screenStartFailureIsHandled() throws IOException {
        try (MockedConstruction<DefaultTerminalFactory> factories = factoryReturning(mock(Terminal.class));
             MockedConstruction<TerminalScreen> screens = mockConstruction(TerminalScreen.class,
                     (screen, context) -> doThrow(new IOException("no screen")).when(screen).startScreen())) {

            LanternaGUI gui = new LanternaGUI(100, 25);

            assertSame(screens.constructed().get(0), gui.getScreen());
        }
    }

    @Test
    void newGameStartsRunningOnTheIntroMenu() throws IOException {
        try (MockedConstruction<LanternaGUI> guis = mockConstruction(LanternaGUI.class)) {

            Game game = new Game();

            assertTrue(game.isRunning());
            assertInstanceOf(IntroMenuState.class, game.getState());
            assertSame(guis.constructed().get(0), game.getGui());
        }
    }
}
