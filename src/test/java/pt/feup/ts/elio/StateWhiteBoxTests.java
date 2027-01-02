package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import com.googlecode.lanterna.input.KeyStroke;
import org.mockito.InOrder;
import pt.feup.ts.elio.model.Game;
import pt.feup.ts.elio.model.Menu;
import pt.feup.ts.elio.controller.Controller;
import pt.feup.ts.elio.gui.GUI;
import pt.feup.ts.elio.view.Viewer;
import pt.feup.ts.elio.state.IntroMenuState;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class StateWhiteBoxTests {

    @Test
    void stepForwardsThePressedKey() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        IntroMenuState state = new IntroMenuState(menu);
        Controller<Menu> controller = mock(Controller.class);
        state.setController(controller);
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        KeyStroke key = new KeyStroke('a', false, false);
        when(gui.getKey()).thenReturn(key);
        state.step(game, gui, 100);
        verify(controller).processKey(game, key);
        verify(controller).step(game, 100);
    }

    @Test
    void stepWithoutKeyOnlyAdvancesTime() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        IntroMenuState state = new IntroMenuState(menu);
        Controller<Menu> controller = mock(Controller.class);
        state.setController(controller);
        Game game = mock(Game.class);
        GUI gui = mock(GUI.class);
        state.step(game, gui, 100);
        verify(controller, never()).processKey(any(), any());
        verify(controller).step(game, 100);
    }

    @Test
    void drawClearsDrawsAndRefreshes() throws IOException {
        Menu menu = new Menu("#000000", "#FFFFFF", 100, 25);
        IntroMenuState state = new IntroMenuState(menu);
        Viewer<Menu> viewer = mock(Viewer.class);
        state.setViewer(viewer);
        GUI gui = mock(GUI.class);
        state.draw(gui);
        InOrder order = inOrder(gui, viewer);
        order.verify(gui).clear();
        order.verify(viewer).draw(gui);
        order.verify(gui).refresh();
    }
}
