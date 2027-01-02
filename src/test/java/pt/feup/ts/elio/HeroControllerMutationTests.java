package pt.feup.ts.elio;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.controller.HeroController;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.enemy.Enemy;
import pt.feup.ts.elio.model.enemy.EnemyFactory;
import pt.feup.ts.elio.model.hero.Gunman;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class HeroControllerMutationTests {
    private final Gunman hero = new Gunman(10, 10);
    private final Arena arena = mock(Arena.class);
    private final HeroController controller = new HeroController(hero);

    @BeforeEach
    void setUp() {
        Enemy farAway = EnemyFactory.createEnemy(Enemy.EnemyType.CRAWLER, new Position(50, 20), 1);
        when(arena.getEnemies()).thenReturn(List.of(farAway));
    }

    @Test
    void movingUpIgnoresDistantEnemies() {
        controller.moveUp(arena);

        assertEquals(hero.getMaxHP(), hero.getHP());
    }

    @Test
    void movingDownIgnoresDistantEnemies() {
        controller.moveDown(arena);

        assertEquals(hero.getMaxHP(), hero.getHP());
    }

    @Test
    void movingLeftIgnoresDistantEnemies() {
        controller.moveLeft(arena);

        assertEquals(hero.getMaxHP(), hero.getHP());
    }

    @Test
    void movingRightIgnoresDistantEnemies() {
        controller.moveRight(arena);

        assertEquals(hero.getMaxHP(), hero.getHP());
    }
}
