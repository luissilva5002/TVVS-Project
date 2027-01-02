package pt.feup.ts.elio;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;
import pt.feup.ts.elio.view.model.EnemyViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class EnemyViewerWhiteBoxTests {

    @ParameterizedTest
    @CsvSource({
            "CRAWLER, C, #FF0000",
            "BRUISER, B, #FF0000",
            "RUNNER, R, #FF0000",
            "BOSS, Z, #FF4000"
    })
    void letterShowsTheType(Enemy.EnemyType type, String symbol, String color) throws IOException {
        GUI gui = mock(GUI.class);
        new EnemyViewer(EnemyFactory.createEnemy(type, 3, 4, 0)).draw(gui);
        verify(gui).drawText(new Position(3, 4), symbol, color, true);
    }
}
