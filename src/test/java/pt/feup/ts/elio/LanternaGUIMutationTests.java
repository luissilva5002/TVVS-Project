package pt.feup.ts.elio;

import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.MockedConstruction;
import pt.feup.ts.elio.gui.LanternaGUI;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.mockConstruction;
import static org.mockito.Mockito.when;

class LanternaGUIMutationTests {
    private static MockedConstruction<DefaultTerminalFactory> factoryReturning(Terminal terminal) {
        return mockConstruction(DefaultTerminalFactory.class, (factory, context) -> {
            when(factory.setInitialTerminalSize(any())).thenReturn(factory);
            when(factory.setPreferTerminalEmulator(true)).thenReturn(factory);
            when(factory.createTerminal()).thenReturn(terminal);
        });
    }

    @Test
    void screenIsBuiltOnTheCreatedTerminal() throws IOException {
        Terminal terminal = mock(Terminal.class);
        List<Object> arguments = new ArrayList<>();
        try (MockedConstruction<DefaultTerminalFactory> factories = factoryReturning(terminal);
             MockedConstruction<TerminalScreen> screens = mockConstruction(TerminalScreen.class,
                     (screen, context) -> arguments.addAll(context.arguments()))) {

            new LanternaGUI(100, 25);

            assertSame(terminal, arguments.get(0));
        }
    }

    @Test
    void screenStartFailureIsReported() throws IOException {
        PrintStream original = System.err;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        System.setErr(new PrintStream(output));
        try (MockedConstruction<DefaultTerminalFactory> factories = factoryReturning(mock(Terminal.class));
             MockedConstruction<TerminalScreen> screens = mockConstruction(TerminalScreen.class,
                     (screen, context) -> org.mockito.Mockito.doThrow(new IOException("no screen")).when(screen).startScreen())) {

            new LanternaGUI(100, 25);
        } finally {
            System.setErr(original);
        }

        assertTrue(output.toString().contains("no screen"));
    }
}
