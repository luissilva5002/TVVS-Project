package pt.feup.ts.elio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pt.feup.ts.elio.model.Arena;
import pt.feup.ts.elio.model.Position;
import pt.feup.ts.elio.model.arena.ProjectileManager;
import pt.feup.ts.elio.model.attackStrategies.Projectile;
import pt.feup.ts.elio.model.hero.Hero;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ProjectileManagerMutationTests {
    private Arena arena;
    private ProjectileManager manager;

    @BeforeEach
    void setUp() {
        arena = mock(Arena.class);
        when(arena.canMove(any())).thenReturn(true);
        manager = new ProjectileManager(arena);
    }

    private void spawn() {
        manager.spawnProjectile(new Position(5, 5), Hero.Direction.RIGHT, 1, 1.0, "#FFFF00", 50, "*");
    }

    @Test
    void elapsedMillisecondsAreConvertedToSeconds() {
        spawn();
        manager.updateProjectiles(100);

        manager.updateProjectiles(100);

        assertEquals(new Position(6, 5), manager.getActiveProjectiles().get(0).getPosition());
    }

    @Test
    void removedProjectilesAreReused() {
        when(arena.canMove(any())).thenReturn(false);
        spawn();
        Projectile first = manager.getActiveProjectiles().get(0);
        manager.updateProjectiles(100);

        spawn();

        assertSame(first, manager.getActiveProjectiles().get(0));
    }
}
