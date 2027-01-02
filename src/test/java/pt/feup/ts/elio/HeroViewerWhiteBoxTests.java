package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.model.hero.Warrior;
import pt.feup.ts.elio.view.model.HeroViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class HeroViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "NONE, X",
            "UP, ▲",
            "DOWN, ▼",
            "LEFT, ◀",
            "RIGHT, ▶"
    })
    void arrowShowsTheDirection(Hero.Direction direction, String symbol) throws IOException {
        Warrior hero = new Warrior(3, 4);
        hero.setDirection(direction);
        GUI gui = mock(GUI.class);
        new HeroViewer(hero).draw(gui);
        verify(gui).drawText(new Position(3, 4), symbol, "#FFD700", true);
    }
}
