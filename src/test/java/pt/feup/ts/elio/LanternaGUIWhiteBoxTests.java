package pt.feup.ts.elio;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.gui.LanternaGUI;
import pt.feup.ts.elio.model.Position;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class LanternaGUIWhiteBoxTests {
    private Screen screen;
    private TextGraphics graphics;
    private LanternaGUI gui;

    @BeforeEach
    void setUp() {
        screen = mock(Screen.class);
        graphics = mock(TextGraphics.class);
        when(screen.newTextGraphics()).thenReturn(graphics);
        gui = new LanternaGUI(screen);
    }

    @Test
    void drawTextAppliesColorsBoldAndPosition() {
        gui.drawText(new Position(3, 4), "hi", "#FF0000", "#00FF00", true);

        verify(graphics).setForegroundColor(TextColor.Factory.fromString("#FF0000"));
        verify(graphics).setBackgroundColor(TextColor.Factory.fromString("#00FF00"));
        verify(graphics).enableModifiers(SGR.BOLD);
        verify(graphics).putString(3, 4, "hi");
    }

    @Test
    void drawTextWithoutBackgroundOrBold() {
        gui.drawText(new Position(1, 2), "ok", "#FFFFFF", false);

        verify(graphics, never()).setBackgroundColor(any());
        verify(graphics).disableModifiers(SGR.BOLD);
        verify(graphics).putString(1, 2, "ok");
    }

    @Test
    void fillBackgroundPaintsTheWholeArea() {
        gui.fillBackground("#000000", 100, 25);

        verify(graphics).setBackgroundColor(TextColor.Factory.fromString("#000000"));
        verify(graphics).fillRectangle(new TerminalPosition(0, 0), new TerminalSize(100, 25), ' ');
    }

    @Test
    void clearRefreshAndCloseAreForwardedToTheScreen() throws IOException {
        gui.clear();
        gui.refresh();
        gui.close();

        verify(screen).clear();
        verify(screen).refresh();
        verify(screen).close();
    }

    @Test
    void getKeyReturnsThePolledInput() throws IOException {
        KeyStroke key = new KeyStroke(KeyType.Enter);
        when(screen.pollInput()).thenReturn(key);

        assertSame(key, gui.getKey());
    }

    @Test
    void gettersExposeScreenAndGraphics() {
        assertSame(screen, gui.getScreen());
        assertSame(graphics, gui.getGraphics());
    }
}
