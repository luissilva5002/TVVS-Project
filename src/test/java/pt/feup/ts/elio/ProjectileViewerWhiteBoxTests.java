package pt.feup.ts.elio;

import org.junit.jupiter.api.Test;
import java.io.IOException;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.hero.Hero;
import pt.feup.ts.elio.view.model.ProjectileViewer;
import pt.feup.ts.elio.gui.GUI;

import static org.mockito.Mockito.*;

class ProjectileViewerWhiteBoxTests {

    @Test
    void drawsTheProjectile() throws IOException {
        Projectile projectile = new Projectile();
        projectile.init(new Position(3, 4), Hero.Direction.UP, 1, 10, "#111111", 5, "*");
        GUI gui = mock(GUI.class);
        new ProjectileViewer(projectile).draw(gui);
        verify(gui).drawText(new Position(3, 4), "*", "#111111", true);
    }
}
